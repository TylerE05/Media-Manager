public class movie extends media {
    public String listnum;

    public movie(String name, int duration, String listnum) {
        super(name, duration);
        this.listnum = listnum;
    }

    @Override
    public void printInfo() {
        System.out.println("===== " + listnum + " =====");
        super.printInfo();
    }
}