public class Rectangle {
    private int x;
    private int y;

    public Rectangle(int xCord, int yCord){
        x = xCord;
        y = yCord;
    }

    public void translate(int xVal, int yVal) {
        x = x + xVal;
        y = y + yVal;
    }

    //public Rectangle translate(int xVal, int yVal){
    //    return new Rectangle(x+xVal, y+yVal);
    //}

    public int getX(){
        return x;
    }

}
