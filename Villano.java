public class Villano extends PersonaMarvel{
    private String planMalvado;

    public Villano(String nombre, String poder, String idSecreta, String planMalvado){
        super(nombre, poder, idSecreta);
        this.planMalvado =planMalvado;
    }

    public String getPlanMalvado(){
        return planMalvado;
    }

    @Override
    public void usarPoder(){
        System.out.println(getNombre() + " usa el poder: "+ getPoder());
    }

    @Override
    public void revelarSecreto(){
        System.out.println(getNombre() + " es realmente: " + getIdSecreta());
        System.out.println("Mi plan malvado es: " + planMalvado);
    }


}
