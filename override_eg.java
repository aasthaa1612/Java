class shape
{
    void draw()
    {
        System.out.println("Can't Say shape Type");
    }
}

class square extends shape
{
    void draw2()
    {
        System.out.println("square shape");
    }
}

public class override_eg {
    public static void main(String[] args)
    {
        shape r = new square();
        r.draw();
    }
    
}
