public class LavarPrato {
    
    public static void main(String []args){

        String prato = "sujo"; // Estado inicail

        System.out.println("Estado: " + prato); // Retorna o estado inicial "sujo"

        prato = pegarPrato(prato); 
        System.out.println("Estado: " + prato); 

        prato = lavarPrato(prato);
        System.out.println("Estado: " + prato);

        prato = enxugarPrato(prato);
        System.out.println("Estado: " + prato);


    }

    public static String pegarPrato(String prato){
        return "Prato na mão, sujo";
    }

    public static String lavarPrato(String estado){
        if (estado.contains("na mão")) {
            return "prato molhado e limpo";
        }
        return "ERRO: não dá para lavar sem pegar";

    }

    public static String enxugarPrato(String estado){
        if(estado.contains("molhado")){
            return "prato seco e guardado";
        }
        return "Não dá para enxugar se não lavou";
    }

}
