package views;

import javafx.scene.shape.Rectangle;

public class rect extends Rectangle{
	Rectangle thi;
	int x;
	int y;
	
	public rect(int x , int y, int x1 ,int x2 ,int x3,int x4){
		thi= new Rectangle(x1,x2,x3,x4);
		this.x=x;
		this.y=y;
	
	}
	public int geX() {
		return (int) (x/50);
	}
	public int geY() {
		return (int) Math.abs((y /50)-14);
	}
	public Rectangle getrec() {
		return thi;
	}
}
