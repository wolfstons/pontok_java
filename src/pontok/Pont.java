package pontok;

public class Pont {
    private int x;
    private int y;
    
    public Pont(int x, int y){
        setx(x);
        sety(y);
    }

    public double tavorigotol(){
        return Math.sqrt(x * x + y * y);
    }
    
    public String allapot(){
        return "pont{" + "x=" + x + ",y=" + y + "}";
    }
    
    public int getx(){
        return x;
    }

    public int gety(){
        return y;
    }

    public void setx(int x){
        if (x > 0){
            this.x = x;
        } else {
            this.x = 0;
        }
    }

    public void sety(int y){
        if (y > 0){
            this.y = y;
        } else {
            this.y = 0;
        }
    }
}