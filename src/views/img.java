package views;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import model.characters.Direction;
import model.characters.Hero;

public class img{

	public static ImagePattern image(Hero h) {
		switch(h.getName()) {
		case("Joel Miller"):
			Image n1=new Image("n1 front.png");
			return new ImagePattern(n1);
		case("Ellie Williams"):
			//System.out.print("Ellie");
			Image n2=new Image("n2 front.png");
			return new ImagePattern(n2);
		case("Tess"):
			//System.out.print("tess");
			Image n3=new Image("n3 front.png");
			return new ImagePattern(n3);
		case("Riley Abel"):
			//System.out.print("Riley");
			Image n4=new Image("n4 front.png");
			return new ImagePattern(n4);
		case("Tommy Miller"):
			//System.out.print("tommy");
			Image n5=new Image("n5 front.png");
			return new ImagePattern(n5);
		case("Bill"):
			//System.out.print("bill");
			Image n6=new Image("n6 front.png");
			return new ImagePattern(n6);
		case("David"):
			//System.out.print("David");
			Image n7=new Image("n7 front.png");
			return new ImagePattern(n7);
		default:
			//System.out.print("Henry");
			Image n8=new Image("n8 front.png");
			return new ImagePattern(n8);
		}
	}
	
	public static Image imag(Hero h) {
		switch(h.getName()) {
		case("Joel Miller"):
			Image n1=new Image("n1 front.png");
			return n1;
		case("Ellie Williams"):
		//	System.out.print("Ellie");
			Image n2=new Image("n2 front.png");
			return n2;
		case("Tess"):
			//System.out.print("tess");
			Image n3=new Image("n3 front.png");
			return n3;
		case("Riley Abel"):
		//	System.out.print("Riley");
			Image n4=new Image("n4 front.png");
			return n4;
		case("Tommy Miller"):
			//System.out.print("tommy");
			Image n5=new Image("n5 front.png");
			return n5;
		case("Bill"):
			//System.out.print("bill");
			Image n6=new Image("n6 front.png");
			return n6;
		case("David"):
			//System.out.print("David");
			Image n7=new Image("n7 front.png");
			return n7;
		default:
			//System.out.print("Henry");
			Image n8=new Image("n8 front.png");
			return n8;
		}
	}
	public static ImagePattern image(Hero h,Direction d) {
		String n = "front";
		switch (d) {
		case DOWN:
			n="down";
			break;
		case LEFT:
			n="left";
			break;
		case RIGHT:
			n="right";
			break;
		case UP:
			n="up";
		}
		/*default :
			n="front";
		}*/
		switch(h.getName()) {
		case("Joel Miller"):
			Image n1=new Image("n1 "+n+".png");
			return new ImagePattern(n1);
		case("Ellie Williams"):
			//System.out.print("Ellie");
			Image n2=new Image("n2 "+n+".png");
			return new ImagePattern(n2);
		case("Tess"):
			//System.out.print("tess");
			Image n3=new Image("n3 "+n+".png");
			return new ImagePattern(n3);
		case("Riley Abel"):
			//System.out.print("Riley");
			Image n4=new Image("n4 "+n+".png");
			return new ImagePattern(n4);
		case("Tommy Miller"):
			//System.out.print("tommy");
			Image n5=new Image("n5 "+n+".png");
			return new ImagePattern(n5);
		case("Bill"):
			//System.out.print("bill");
			Image n6=new Image("n6 "+n+".png");
			return new ImagePattern(n6);
		case("David"):
			//System.out.print("David");
			Image n7=new Image("n7 "+n+".png");
			return new ImagePattern(n7);
		default:
			//System.out.print("Henry");
			Image n8=new Image("n8 "+n+".png");
			return new ImagePattern(n8);
		}
	
		
	}}
