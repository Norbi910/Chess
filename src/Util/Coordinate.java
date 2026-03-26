package Util;

public class Coordinate {
    public int x;
    public int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public Coordinate() {
        this(0,0);
    }

    public Coordinate subtract( Coordinate c2) {
       return new Coordinate(c2.x - this.x, c2.y - this.y );
    }
    public Coordinate add( Coordinate c2) {
        return new Coordinate(c2.x + this.x, c2.y + this.y );
    }

    //returns to coordinate's baseVector x,y = {-1, 0, 1}
    public Coordinate boardNormalize() {
        return new Coordinate(x/Math.min(1, Math.abs(x)), y/Math.min(1, Math.abs(y)));
    }

    @Override
    public String toString() {
        return String.format("(%d, %d)", x, y);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinate that)) return false;
        return x == that.x && y == that.y;
    }

}
