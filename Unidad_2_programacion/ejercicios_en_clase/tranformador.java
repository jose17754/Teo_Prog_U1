import java.util.Scanner;

public class tranformador {
    public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        String cordenadas="  ",aux=" ";
        String val1=" ",val2=" ";
        char parent1='(',parent2=')',puncom=';';
        cordenadas=leedor.next();
        System.out.println(cordenadas);
        char letra=' ',letra2=' ';

        for (int i = 0; i < cordenadas.length(); i++) {
            letra = cordenadas.charAt(i);
            if(letra==parent1||letra==puncom){
            }else{
                val1=val1+letra;
            }
             if(letra==puncom){
                for(int t=letra; t<cordenadas.length();t++);

            letra = cordenadas.charAt(i);
            break;
            }
        }
        //String aux = Character.toString(val1);
            /***for(int i2 = 0; i2 < cordenadas.length(); i2++){
            letra2 = cordenadas.charAt(i2);
                if(letra2==';'){
                    letra=letra2;
                    break;
                }
            }***/
            for (int i = 0; i < cordenadas.length(); i++) {
            letra = cordenadas.charAt(i);
            if(letra==puncom||letra==parent2){
            }else{
                val2=val2+letra;
            }
        }
        System.out.println(val1);
        System.out.println(val2);



        leedor.close();
    }
}
