#include <Wire.h>
#include <LiquidCrystal_I2C.h>
#include <Keypad.h>
#include <Servo.h>
#include <EEPROM.h>

// LCD
LiquidCrystal_I2C lcd(0x27, 16, 2);

// SERVO
Servo puerta;
const int PIN_SERVO = A0;
const int PUERTA_CERRADA = 0;
const int PUERTA_ABIERTA = 90;

// SENSOR ULTRASONICO
const int TRIG = 10;
const int ECHO = 11;
const int DISTANCIA_MAXIMA = 10;

// PULSADOR INTERNO
const int PULSADOR = 12;

// BUZZER
const int BUZZER = 13;

// TECLADO 4x4
const byte FILAS = 4;
const byte COLUMNAS = 4;

char teclas[FILAS][COLUMNAS] = {
  {'1', '2', '3', 'A'},
  {'4', '5', '6', 'B'},
  {'7', '8', '9', 'C'},
  {'*', '0', '#', 'D'}
};

byte pinesFilas[FILAS] = {2, 3, 4, 5};
byte pinesColumnas[COLUMNAS] = {6, 7, 8, 9};

Keypad teclado = Keypad(
  makeKeymap(teclas),
  pinesFilas,
  pinesColumnas,
  FILAS,
  COLUMNAS
);

// CONTRASEÑA Y EEPROM
String claveCorrecta = "1111";

const int DIRECCION_EEPROM = 0;
const int DIRECCION_MARCA = 10;
const byte MARCA_EEPROM = 165;

// ESTADOS DEL SISTEMA
bool modoAutomatico = false;
bool puertaAbierta = false;
bool esperandoCierre = false;
bool modoPermanente = false;
bool sistemaBloqueado = false;

unsigned long tiempoApertura = 0;
const unsigned long TIEMPO_ESPERA = 5000;

// ESTADO ANTERIOR AL BLOQUEO
bool automaticoAntesBloqueo = false;
bool puertaAntesBloqueo = false;
bool cierreAntesBloqueo = false;
unsigned long inicioBloqueo = 0;

// PULSACIONES RAPIDAS
byte numeroPulsaciones = 0;
unsigned long tiempoPrimeraPulsacion = 0;
const unsigned long INTERVALO_TRIPLE = 1500;

int ultimaLectura = HIGH;
int estadoEstable = HIGH;
unsigned long ultimoCambio = 0;
const unsigned long ANTIRREBOTE = 35;

// SENSOR
int distancia = 999;
bool personaDetectadaAnterior = false;

// MENU
enum Estado {
  MENU,
  CLAVE_A,
  CLAVE_B_ACTUAL,
  CLAVE_B_NUEVA,
  CLAVE_B_CONFIRMAR,
  CLAVE_D,
  ESTADO_SISTEMA,
  MENSAJE
};

Estado estado = MENU;

String claveIngresada = "";
String nuevaClave = "";

unsigned long tiempoMensaje = 0;
unsigned long tiempoMenu = 0;
unsigned long tiempoEstado = 0;

byte paginaMenu = 0;

// FUNCIONES EEPROM

void guardarClave() {
  for (int i = 0; i < 4; i++) {
    EEPROM.update(DIRECCION_EEPROM + i, claveCorrecta[i]);
  }

  EEPROM.update(DIRECCION_MARCA, MARCA_EEPROM);
}

void cargarClave() {
  if (EEPROM.read(DIRECCION_MARCA) == MARCA_EEPROM) {
    String claveGuardada = "";

    for (int i = 0; i < 4; i++) {
      char caracter = EEPROM.read(DIRECCION_EEPROM + i);

      if (caracter < '0' || caracter > '9') {
        claveGuardada = "";
        break;
      }

      claveGuardada += caracter;
    }

    if (claveGuardada.length() == 4) {
      claveCorrecta = claveGuardada;
      return;
    }
  }

  claveCorrecta = "1111";
  guardarClave();
}

// FUNCIONES DE LA PUERTA

void abrirPuerta() {
  if (!puertaAbierta) {
    puerta.write(PUERTA_ABIERTA);
    puertaAbierta = true;
  }

  esperandoCierre = true;
  tiempoApertura = millis();
}

void cerrarPuerta() {
  puerta.write(PUERTA_CERRADA);
  puertaAbierta = false;
  esperandoCierre = false;
}

void medirDistancia() {
  digitalWrite(TRIG, LOW);
  delayMicroseconds(2);

  digitalWrite(TRIG, HIGH);
  delayMicroseconds(10);

  digitalWrite(TRIG, LOW);

  unsigned long duracion = pulseIn(ECHO, HIGH, 30000);

  if (duracion == 0) {
    distancia = 999;
  } else {
    distancia = duracion * 0.034 / 2;
  }
}

// FUNCIONES DEL BUZZER

void pitido() {
  tone(BUZZER, 1000, 150);
  delay(180);
  noTone(BUZZER);
}

void alarmaTriple() {
  for (int i = 0; i < 3; i++) {
    tone(BUZZER, 1500);
    delay(120);
    noTone(BUZZER);
    delay(100);
  }
}

// ALARMA INTERMITENTE TIPO SIRENA

void controlarAlarmaMonstruo() {
  unsigned long ciclo = millis() % 2400;

  if (ciclo < 1000) {
    int frecuencia = map(ciclo, 0, 1000, 450, 1800);
    tone(BUZZER, frecuencia);
  }
  else if (ciclo < 1800) {
    int frecuencia = map(ciclo, 1000, 1800, 1800, 500);
    tone(BUZZER, frecuencia);
  }
  else {
    noTone(BUZZER);
  }
}

// MENSAJES LCD

void mostrarMensaje(String linea1, String linea2) {
  lcd.clear();
  lcd.setCursor(0, 0);
  lcd.print(linea1);
  lcd.setCursor(0, 1);
  lcd.print(linea2);

  estado = MENSAJE;
  tiempoMensaje = millis();
}

void volverMenu() {
  estado = MENU;
  claveIngresada = "";
  nuevaClave = "";
  paginaMenu = 0;
  tiempoMenu = millis();

  lcd.clear();
  lcd.setCursor(0, 0);
  lcd.print("Sistema de");
  lcd.setCursor(0, 1);
  lcd.print("puerta automat.");
}

void mostrarMenu() {
  if (millis() - tiempoMenu >= 2500) {
    tiempoMenu = millis();
    paginaMenu = (paginaMenu + 1) % 4;
    lcd.clear();
  }

  if (paginaMenu == 0) {
    lcd.setCursor(0, 0);
    lcd.print("A:Modo automatico");
    lcd.setCursor(0, 1);
    lcd.print("Seleccione A");
  }

  if (paginaMenu == 1) {
    lcd.setCursor(0, 0);
    lcd.print("B:Cambiar clave");
    lcd.setCursor(0, 1);
    lcd.print("Seleccione B");
  }

  if (paginaMenu == 2) {
    lcd.setCursor(0, 0);
    lcd.print("C:Estado sistema");
    lcd.setCursor(0, 1);
    lcd.print("Seleccione C");
  }

  if (paginaMenu == 3) {
    lcd.setCursor(0, 0);
    lcd.print("D:Bloqueo segur.");
    lcd.setCursor(0, 1);
    lcd.print("Seleccione D");
  }
}

void mostrarEntrada(String titulo) {
  lcd.clear();
  lcd.setCursor(0, 0);
  lcd.print(titulo);
  lcd.setCursor(0, 1);

  for (int i = 0; i < claveIngresada.length(); i++) {
    lcd.print("*");
  }
}

void iniciarClave(Estado nuevoEstado, String titulo) {
  claveIngresada = "";
  estado = nuevoEstado;
  mostrarEntrada(titulo);
}

// PANTALLA DE BLOQUEO

void mostrarPantallaBloqueo() {
  lcd.clear();
  lcd.setCursor(0, 0);
  lcd.print("SISTEMA BLOQUEAD");
  lcd.setCursor(0, 1);
  lcd.print("Clave: ");

  for (int i = 0; i < claveIngresada.length(); i++) {
    lcd.print("*");
  }
}

// ACTIVAR MODO PERMANENTE / EMERGENCIA

void cambiarModoPermanente() {
  if (sistemaBloqueado) {
    return;
  }

  if (!modoPermanente) {
    modoPermanente = true;
    modoAutomatico = false;

    abrirPuerta();
    esperandoCierre = false;

    claveIngresada = "";
    numeroPulsaciones = 0;

    mostrarPantallaBloqueo();
  }
}

// PULSADOR INTERNO

void controlarPulsador() {
  int lectura = digitalRead(PULSADOR);

  // Detectar cambios en la lectura
  if (lectura != ultimaLectura) {
    ultimoCambio = millis();
    ultimaLectura = lectura;
  }

  // Comprobar que la lectura sea estable
  if (millis() - ultimoCambio >= ANTIRREBOTE) {

    if (lectura != estadoEstable) {
      estadoEstable = lectura;

      // Registrar solamente cuando se presiona el botón
      if (estadoEstable == LOW &&
          !sistemaBloqueado &&
          !modoPermanente) {

        if (numeroPulsaciones == 0) {
          tiempoPrimeraPulsacion = millis();
          numeroPulsaciones = 1;
        }
        else if (millis() - tiempoPrimeraPulsacion <= INTERVALO_TRIPLE) {
          numeroPulsaciones++;
        }
        else {
          numeroPulsaciones = 1;
          tiempoPrimeraPulsacion = millis();
        }

        // TRES PULSACIONES: ACTIVAR EMERGENCIA
        if (numeroPulsaciones >= 3) {
          numeroPulsaciones = 0;
          cambiarModoPermanente();
          return;
        }
      }
    }
  }

  // Si no completa las tres pulsaciones,
  // una o dos pulsaciones abren la puerta
  if (numeroPulsaciones > 0 &&
      millis() - tiempoPrimeraPulsacion > INTERVALO_TRIPLE) {

    byte pulsaciones = numeroPulsaciones;
    numeroPulsaciones = 0;

    if (pulsaciones < 3 &&
        !sistemaBloqueado &&
        !modoPermanente) {
      abrirPuerta();
    }
  }
}

// ACTIVAR BLOQUEO DE SEGURIDAD

void activarBloqueoSeguridad() {
  automaticoAntesBloqueo = modoAutomatico;
  puertaAntesBloqueo = puertaAbierta;
  cierreAntesBloqueo = esperandoCierre;

  inicioBloqueo = millis();

  sistemaBloqueado = true;
  numeroPulsaciones = 0;
  claveIngresada = "";

  noTone(BUZZER);
  mostrarPantallaBloqueo();
}

// DESACTIVAR BLOQUEO DE SEGURIDAD

void desactivarBloqueoSeguridad() {
  unsigned long duracionBloqueo = millis() - inicioBloqueo;

  sistemaBloqueado = false;

  modoAutomatico = automaticoAntesBloqueo;
  puertaAbierta = puertaAntesBloqueo;
  esperandoCierre = cierreAntesBloqueo;

  if (esperandoCierre) {
    tiempoApertura += duracionBloqueo;
  }

  personaDetectadaAnterior = false;
  claveIngresada = "";

  noTone(BUZZER);
  alarmaTriple();

  mostrarMensaje("BLOQUEO", "DESACTIVADO");
}

// CONTROL DE CONTRASEÑA EN BLOQUEO

void controlarClaveBloqueo(char tecla) {
  if (tecla >= '0' && tecla <= '9') {
    if (claveIngresada.length() < 4) {
      claveIngresada += tecla;
      mostrarPantallaBloqueo();
    }
  }

  if (tecla == '#' && claveIngresada.length() == 4) {
    if (claveIngresada == claveCorrecta) {

      if (sistemaBloqueado) {
        desactivarBloqueoSeguridad();
      }
      else if (modoPermanente) {
        modoPermanente = false;

        esperandoCierre = true;
        tiempoApertura = millis();

        noTone(BUZZER);
        alarmaTriple();

        mostrarMensaje("MODO EMERGENCIA", "DESACTIVADO");
      }
    }
    else {
      claveIngresada = "";
      mostrarPantallaBloqueo();
    }
  }
}

// ESTADO DEL SISTEMA

void mostrarEstado() {
  if (millis() - tiempoEstado >= 500) {
    tiempoEstado = millis();

    lcd.clear();
    lcd.setCursor(0, 0);

    if (sistemaBloqueado || modoPermanente) {
      lcd.print("SISTEMA BLOQUEADO");
    }
    else if (modoAutomatico) {
      lcd.print("MODO AUTOMATICO");
    }
    else {
      lcd.print("MODO MANUAL");
    }

    lcd.setCursor(0, 1);

    if (puertaAbierta) {
      lcd.print("Puerta: ABIERTA");
    }
    else {
      lcd.print("Puerta: CERRADA");
    }
  }
}

// CONTROL DEL TECLADO

void controlarTeclado() {
  char tecla = teclado.getKey();

  if (tecla == NO_KEY) {
    return;
  }

  // EN EMERGENCIA O BLOQUEO SOLO SE ACEPTA LA CONTRASEÑA

  if (sistemaBloqueado || modoPermanente) {
    controlarClaveBloqueo(tecla);
    return;
  }

  if (tecla == '*' && estado != MENU) {
    volverMenu();
    return;
  }

  if (estado == MENU) {

    if (tecla == 'A') {
      iniciarClave(CLAVE_A, "Ingrese clave:");
    }

    if (tecla == 'B') {
      iniciarClave(CLAVE_B_ACTUAL, "Clave actual:");
    }

    if (tecla == 'C') {
      estado = ESTADO_SISTEMA;
      tiempoEstado = 0;
      lcd.clear();
    }

    if (tecla == 'D') {
      iniciarClave(CLAVE_D, "Clave seguridad:");
    }

    return;
  }

  if (estado == ESTADO_SISTEMA) {
    return;
  }

  if (estado == MENSAJE) {
    return;
  }

  if (tecla >= '0' && tecla <= '9') {
    if (claveIngresada.length() < 4) {
      claveIngresada += tecla;

      lcd.setCursor(0, 1);
      lcd.print("                ");
      lcd.setCursor(0, 1);

      for (int i = 0; i < claveIngresada.length(); i++) {
        lcd.print("*");
      }
    }
  }

  if (tecla == '#' && claveIngresada.length() == 4) {

    // TECLA A: MODO AUTOMATICO

    if (estado == CLAVE_A) {

      if (claveIngresada == claveCorrecta) {
        modoAutomatico = !modoAutomatico;

        if (modoAutomatico) {
          mostrarMensaje("MODO AUTOMATICO", "ACTIVADO");
        }
        else {
          mostrarMensaje("MODO AUTOMATICO", "DESACTIVADO");
        }
      }
      else {
        mostrarMensaje("CLAVE INCORRECTA", "INTENTE OTRA VEZ");
      }
    }

    // TECLA B: COMPROBAR CLAVE ACTUAL

    else if (estado == CLAVE_B_ACTUAL) {

      if (claveIngresada == claveCorrecta) {
        iniciarClave(CLAVE_B_NUEVA, "Nueva clave:");
      }
      else {
        mostrarMensaje("CLAVE INCORRECTA", "CAMBIO CANCELADO");
      }
    }

    // TECLA B: INGRESAR NUEVA CLAVE

    else if (estado == CLAVE_B_NUEVA) {

      nuevaClave = claveIngresada;
      iniciarClave(CLAVE_B_CONFIRMAR, "Repita clave:");
    }

    // TECLA B: CONFIRMAR NUEVA CLAVE

    else if (estado == CLAVE_B_CONFIRMAR) {

      if (claveIngresada == nuevaClave) {
        claveCorrecta = nuevaClave;
        guardarClave();

        mostrarMensaje("CLAVE CAMBIADA", "Y GUARDADA");
      }
      else {
        mostrarMensaje("NO COINCIDEN", "CAMBIO CANCELADO");
      }
    }

    // TECLA D: BLOQUEO DE SEGURIDAD

    else if (estado == CLAVE_D) {

      if (claveIngresada == claveCorrecta) {
        activarBloqueoSeguridad();
      }
      else {
        mostrarMensaje("CLAVE INCORRECTA", "INTENTE OTRA VEZ");
      }
    }

    claveIngresada = "";
  }
}

// CONFIGURACION

void setup() {
  pinMode(TRIG, OUTPUT);
  pinMode(ECHO, INPUT);

  pinMode(PULSADOR, INPUT_PULLUP);
  pinMode(BUZZER, OUTPUT);

  puerta.attach(PIN_SERVO);
  puerta.write(PUERTA_CERRADA);

  lcd.init();
  lcd.backlight();

  cargarClave();

  mostrarMensaje("SISTEMA PUERTA", "INICIANDO...");
}

// BUCLE PRINCIPAL

void loop() {

  // BLOQUEO DE SEGURIDAD

  if (sistemaBloqueado) {
    controlarAlarmaMonstruo();

    char tecla = teclado.getKey();

    if (tecla != NO_KEY) {
      controlarClaveBloqueo(tecla);
    }

    return;
  }

  // MODO DE EMERGENCIA / PERMANENTE

  if (modoPermanente) {
    controlarAlarmaMonstruo();

    char tecla = teclado.getKey();

    if (tecla != NO_KEY) {
      controlarClaveBloqueo(tecla);
    }

    return;
  }

  noTone(BUZZER);

  // FUNCIONAMIENTO NORMAL

  controlarTeclado();

  if (sistemaBloqueado || modoPermanente) {
    return;
  }

  // LEER EL PULSADOR ANTES DEL SENSOR
  controlarPulsador();

  if (sistemaBloqueado || modoPermanente) {
    return;
  }

  medirDistancia();

  bool personaDetectada = distancia <= DISTANCIA_MAXIMA;

  // DETECCION DE PERSONAS

  if (modoAutomatico && personaDetectada) {

    if (!personaDetectadaAnterior) {
      abrirPuerta();
      pitido();
    }
    else {
      tiempoApertura = millis();
    }
  }

  // CIERRE AUTOMATICO

  if (esperandoCierre &&
      millis() - tiempoApertura >= TIEMPO_ESPERA) {

    if (!personaDetectada) {
      cerrarPuerta();
    }
    else {
      tiempoApertura = millis();
    }
  }

  personaDetectadaAnterior = personaDetectada;

  // ACTUALIZAR PANTALLA

  if (estado == MENU) {
    mostrarMenu();
  }

  if (estado == ESTADO_SISTEMA) {
    mostrarEstado();
  }

  if (estado == MENSAJE &&
      millis() - tiempoMensaje >= 1800) {

    volverMenu();
  }
}
