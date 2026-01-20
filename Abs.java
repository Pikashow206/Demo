import java.util.*;

abstract class shape{
    abstract void draw();

    void message(){
        System.out.println("this is shape class");
    }
}
class square extends shape{
    void draw(){
        System.out.println("drawing square");
    }
}

public class Abs {
    public static void main(String[] args) {
        shape s = new square();
        s.message();
        s.draw();
    }
}
