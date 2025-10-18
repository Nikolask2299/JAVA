
class RoundHole {
    private double radius;

    public RoundHole(double radius){
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }

    public boolean fits(RoundPeg peg){
        boolean res;
        res = (this.getRadius() >= peg.getRadius());
        return res;
    }
}

class RoundPeg {
    private double radius;

    public RoundPeg(){}

    public RoundPeg(double radius){
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }
}

class SquarePeg {
    private double width;

    public SquarePeg(double width){
        this.width = width;
    }

    public double getWidth(){
        return width;
    }

    public double getSquare(){
        double res;
        res = Math.pow(this.width, 2);
        return res;
    }
}

class SquarePegAdapter extends RoundPeg {
    private SquarePeg peg;

    public SquarePegAdapter(SquarePeg peg) {
        this.peg = peg;
    }
   
    @Override
    public double getRadius(){
        double res;
        res = Math.sqrt(Math.pow((peg.getWidth() / 2), 2) * 2);
        return res;
    }

}



public class AdapterExample {
    public static void main(String[] args) {
        RoundHole hole = new RoundHole(6);
        RoundPeg rpeg = new RoundPeg(5);
        if (hole.fits(rpeg)){
            System.out.println("Round peg r5 fits round hole r5.");
        }

        SquarePeg smallSqPeg = new SquarePeg(2);
        SquarePeg largeSqPeg = new SquarePeg(20);
        
        SquarePegAdapter smallSqPegAdapter = new SquarePegAdapter(smallSqPeg);
        SquarePegAdapter largeSqPegAdapter = new SquarePegAdapter(largeSqPeg);
        if (hole.fits(smallSqPegAdapter)) {
            System.out.println("Square peg w2 fits round hole r5.");
        }
        if (!hole.fits(largeSqPegAdapter)) {
            System.out.println("Square peg w20 does not fit into round hole r5.");
        }
    }    
}
