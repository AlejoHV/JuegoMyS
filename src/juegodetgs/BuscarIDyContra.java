package juegodetgs;


import java.util.ArrayList;

public class BuscarIDyContra {
    
     public int Contador(ArrayList<String> dataArrayList, String ID, String contraseña, int toks, int tokscon) {
    int contador = 0;

    for (String registro : dataArrayList) {
        // Dividir la línea actual en tokens utilizando ';' como separador
        String[] tokens = registro.split(",");

        // Asegurarse de que haya al menos 3 elementos y verificar si el tercer elemento es "M"
        if (tokens.length > 2 &&    ID.equalsIgnoreCase(tokens[toks])&&tokens.length > 2 &&    contraseña.equalsIgnoreCase(tokens[tokscon])) {
            contador++;
            break;
        }
    }

    return contador;
}
     
          public int Recuenta(ArrayList<String> dataArrayList, String ID, String correo, int toks, int tokscon) {
    int contador = 0;

    for (String registro : dataArrayList) {
        // Dividir la línea actual en tokens utilizando ';' como separador
        String[] tokens = registro.split(",");

        // Asegurarse de que haya al menos 3 elementos y verificar si el tercer elemento es "M"
        if (tokens.length >3 &&    ID.equalsIgnoreCase(tokens[toks])&&tokens.length > 3&&    correo.equalsIgnoreCase(tokens[tokscon])) {
            contador++;
            break;
        }
    }

    return contador;
}
     
     public String BuscarNombre(ArrayList<String> dataArrayList, String ID, String contraseña, int toks, int tokscon){
         String nombre = null;
         
         for (String registro : dataArrayList) {
   
        String[] tokens = registro.split(",");

     
        if (tokens.length > 2 &&    ID.equalsIgnoreCase(tokens[toks])&&tokens.length > 2 &&    contraseña.equalsIgnoreCase(tokens[tokscon])) {
            nombre = tokens[0];
            break;
        }
    }
         
         return nombre;
     }
     
     
      public void Buscarycambiarcontraseña(ArrayList<String> dataArrayList, String ID, String contraseña, int toks){
         
         
         for (String registro : dataArrayList) {
   
        String[] tokens = registro.split(",");

     
        if (tokens.length > 2 &&    ID.equalsIgnoreCase(tokens[toks])&&tokens.length > 2 ) {
            contraseña = tokens[2];
            break;
        }
    }
     }
     
}
