public class Bibliotecar extends User{
    private final int staz;

    public Bibliotecar(int id, String name, int staz) {
        super(id, name);
        this.staz = staz;
    }

    public int getStaz() {
        return staz;
    }

    void ban() {
        System.out.println("Покиньте библиотеку!!!!");
    }

    void uznatStaz(){
        System.out.println(getName() + " работает " + getStaz() + " лет");
    }
}
