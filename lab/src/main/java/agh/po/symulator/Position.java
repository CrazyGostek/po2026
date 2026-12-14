package agh.po.symulator;

public class Position {
    private double x, y;

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void move(double dt, double speed, Position position) {
        while (true) {
            double distance = Math.sqrt(Math.pow(position.x - this.x, 2) + Math.pow(position.y - this.y, 2));
            double dx = speed * dt * (position.x - this.x) / distance;
            x += dx;
            double dy = speed * dt * (position.y - this.y) / distance;
            y += dy;
            System.out.printf("X: %s, Y: %s%n", dx, dy);
        }
    }

    public String getPosition() {
        return String.format("%s, %s", x, y);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
