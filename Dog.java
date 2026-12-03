public class Dog {
    private int id;
    private String ime;
    private int godine;
    private String rasa;
    private String status;
    private String velicina;

    public Dog(int id,String ime,int godine,String rasa,String status,String velicina){
        this.id=id;
        this.ime=ime;
        this.godine=godine;
        this.rasa=rasa;
        this.status=status;
        this.velicina=velicina;
    }

    //Getteri
    public int getId(){
        return id;
    }
    public String getIme(){
        return ime;
    }
    public int getGodine(){
        return godine;
    }
    public String getRasa(){
        return rasa;
    }
    public String getStatus(){
        return status;
    }
    public String getVelicina(){
        return velicina;
    }
}
