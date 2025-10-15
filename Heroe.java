public class Heroe  extends PersonaMarvel{

    
    public Heroe (String nombre, String poder, String idSecreta){
        super(nombre, poder, idSecreta);
    }


    @Override 
    public void usarPoder(){
        System.out.println(getNombre()+ " usa el poder: "+ getPoder()+ " para salvar a las personas");
    }

    @Override
    public void revelarSecreto (){
        System.out.println(getNombre()+" es realmente: "+ getIdSecreta());

    }

    public void salvarCiudad (){
        System.out.println(getNombre()+ " esta salvando la ciudad");
    }

}
