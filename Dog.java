public class Dog {
    private int id;
    private String name;
    private int age;
    private String breed;
    private String status;
    private String size;

    public Dog(int id,String name,int age,String breed,String status,String size){
        this.id=id;
        this.name=name;
        this.age=age;
        this.breed=breed;
        this.status=status;
        this.size=size;
    }

    //Getteri
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getBreed(){
        return breed;
    }
    public String getStatus(){
        return status;
    }
    public String getSize(){
        return size;
    }
}
