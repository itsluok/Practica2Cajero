package model;
import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Usuario> usuarios;

    public Banco(){
        usuarios = new ArrayList<>();
        usuarios.add(new Usuario("1234", "Juan" , 1000));
        usuarios.add(new Usuario("5678","Maria",2500));
    }

    public Usuario autenticar(String pin){
        for(Usuario u : usuarios){
            if(u.getPin().equals(pin)){
            return u;
        }
    }
    return null;
    }
}
