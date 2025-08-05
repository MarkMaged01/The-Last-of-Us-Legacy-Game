package views;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.characters.Direction;
import model.characters.Explorer;
import model.characters.Fighter;
import model.characters.Hero;
import model.characters.Medic;
import model.characters.Zombie;
import model.collectibles.Vaccine;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import model.world.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import engine.Game;
import exceptions.InvalidTargetException;
import exceptions.MovementException;
import exceptions.NoAvailableResourcesException;
import exceptions.NotEnoughActionsException;

public class Main extends Application implements EventHandler<ActionEvent> {
	static Stage window=new Stage();
	Scene choose,field,welcome;
	model.characters.Character target;
	Hero current;
	int maps=750;
	int hm=15;
	Rectangle[][] grid = new Rectangle[15] [15];
	int cells = maps /hm;
	ArrayList<StackPane> stats=new ArrayList<StackPane>();
	BorderPane map = new BorderPane();
	ArrayList <Button> n=new ArrayList<Button>();
	 
	 
	 
	public static void main(String[] args) throws IOException, LineUnavailableException, UnsupportedAudioFileException {
		Game.loadHeroes("Heroes.csv");
		launch(args);
		Scanner scanner = new Scanner(System.in);
		  
		  File file = new File("beep.wav");
		  AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
		  Clip clip = AudioSystem.getClip();
		  clip.open(audioStream);
		  String response = "";
		  clip.start();
		System.out.print("thank you for playing ");
		System.out.print(Game.heroes.get(0).getName());
	}
	
	@Override
	public void start(Stage Pristage) throws Exception {
		
		//Group root=new Group();
		//Scene scene=new Scene(root,750,700,Color.LIGHTSKYBLUE);
		//Scene scene=new Scene(root,Color.BLUE,);
		window.setTitle("The Last of Us");
		Image icon =new Image("icon.png.jpg");
		window.getIcons().add(icon);
		//stage.setWidth(700);
		//stage.setHeight(700);
		window.setFullScreen(true);
		//stage.setFullScreenExitHint("you cant escape unless you press q");
		//stage.setFullScreenExitKeyCombination(KeyCombination.valueOf("q"));
		//Pristage.setScene(scene);
		//Pristage.show();
		//Pristage.setScene(choose);
		//Pristage.show();
		scene();
	}
	public void scene() throws Exception{
		/*InputStream stream = new FileInputStream("/Users/Moemen/Desktop/pic.jpeg");

        Image image = new Image(stream);
        ImageView imageView = new ImageView();
        imageView.setImage(image);*/
		Button n =new Button("Play Game");
		 n.setPrefSize(150, 110);
		n.setOnAction(e->{
			try {
				scene2();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		});
		 Image image = new Image("hihi.png");
	     ImageView V2 = new ImageView();
	     V2.setImage(image);
	     
	     V2.setX(0);
	     V2.setY(0);
	     V2.setFitWidth(1800);
	     V2.setPreserveRatio(true);
	     
	     Group root = new Group(V2);
	     StackPane layout2 = new StackPane();
	     layout2.getChildren().addAll(root, n);

	     welcome = new Scene(layout2,1100,780);
	        
		
		
		
		window.setScene(welcome);
		window.setFullScreen(true);
		window.show();
		
	}
	public void scene2() throws Exception{
		//Text start =new Text("welcome to /\n THE LAST OF US");
		//start.setScaleX(10);
		//start.setScaleY(10);
		window.setFullScreen(true);
		Button n1=new Button("Joel\nFIGH\nHp:140\nMaxAct:5\nDmg:30");
		Button n2=new Button("Ellie \nMED\nHp:110\nMaxAct:6\nDmg:15");
		Button n3=new Button("Tess\nEXP\nHp:80\nMaxAct:6\nDmg:20");
		Button n4=new Button("Riley \nEXP\nHp:90\nMaxAct:5\nDmg:25");
		Button n5=new Button("Tommy \nEXP\nHp:95\nMaxAct:5\nDmg:25");
		Button n6=new Button("Bill\nMED\nHp:100\nMaxAct:7\nDmg:10");
		Button n7=new Button("David\nFIGH\nHp:150\nMaxAct:4\nDmg:35");
		Button n8=new Button("Henry"+"\n"+"MED"+"\n"+"Hp:105"+"\n"+"MaxAct:6"+"\n"+"Dmg:15");
		Image img1 = new Image("n1 front.png");
	    ImageView view1 = new ImageView(img1);
	    view1.setFitHeight(80);
	    view1.setPreserveRatio(true);
	    n1.setPrefSize(150, 110);
	    n1.setGraphic(view1);
		n1.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(0));
							current =Game.availableHeroes.get(0);
							field();
							
			} );
		Image img2 = new Image("n2 front.png");
	    ImageView view2 = new ImageView(img2);
	    view2.setFitHeight(80);
	    view2.setPreserveRatio(true);
	    n2.setPrefSize(150, 110);
	    n2.setGraphic(view2);
		n2.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(1));
							current =Game.availableHeroes.get(1);
							field();
							
			} );
		Image img3 = new Image("n3 front.png");
	    ImageView view3 = new ImageView(img3);
	    view3.setFitHeight(80);
	    view3.setPreserveRatio(true);
	    n3.setPrefSize(150, 110);
	    n3.setGraphic(view3);
		n3.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(2));
							current =Game.availableHeroes.get(2);
							field();		
							
			} );		
		Image img4 = new Image("n4 front.png");
	    ImageView view4 = new ImageView(img4);
	    view4.setFitHeight(80);
	    view4.setPreserveRatio(true);
	    n4.setPrefSize(150, 110);
	    n4.setGraphic(view4);
		n4.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(3));
							current =Game.availableHeroes.get(3);
							field();			
							
			} );
		Image img5 = new Image("n5 front.png");
	    ImageView view5 = new ImageView(img5);
	    view5.setFitHeight(80);
	    view5.setPreserveRatio(true);
	    n5.setPrefSize(150, 110);
	    n5.setGraphic(view5);
		n5.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(4));
							current =Game.availableHeroes.get(4);
							field();		
							
			} );
		Image img6 = new Image("n6 front.png");
	    ImageView view6 = new ImageView(img6);
	    view6.setFitHeight(80);
	    view6.setPreserveRatio(true);
	    n6.setPrefSize(150, 110);
	    n6.setGraphic(view6);
		n6.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(5));
							current =Game.availableHeroes.get(5);
							field();
							
			} );
		Image img7 = new Image("n7 front.png");
	    ImageView view7 = new ImageView(img7);
	    view7.setFitHeight(80);
	    view7.setPreserveRatio(true);
	    n7.setPrefSize(150, 110);
	    n7.setGraphic(view7);
		n7.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(6));
							current =Game.availableHeroes.get(6);
							field();
							
		} );
		Image img8 = new Image("n8 front.png");
	    ImageView view8 = new ImageView(img8);
	    view8.setFitHeight(80);
	    view8.setPreserveRatio(true);
	    n8.setPrefSize(150, 110);
	    n8.setGraphic(view8);
		n8.setOnAction(e ->{Game.startGame(Game.availableHeroes.get(7));
							current =Game.availableHeroes.get(7);
							field();
							
		} );
		
		//GridPane a=new GridPane();
		//a.setPadding(new Insets(20,50,20,20));
		HBox root =new HBox();
		root.getChildren().addAll(n1,n2,n3,n4,n5,n6,n7,n8);
		root.setAlignment(Pos.CENTER);
		Image img55 = new Image("n2 front.png");
		choose=new Scene(root,1100,780,Color.RED);
		choose.setFill(new ImagePattern(img55));
		
		//a.getChildren().addAll(root,start);
		
		window.setScene(choose);
		window.setFullScreen(true);
		window.show();
		
		
		
	}
	//**********************************************************************************************************************
	public void field() {
		
		
		map.setRight(stat());


        Pane c=new Pane();
        
        for(int i = 0; i < maps; i += cells){
            for(int j = 0; j < maps; j += cells){
                rect rec = new rect(i,j,i+50, j+50, cells, cells);
                rec.getrec().setOnMousePressed(e->{
                	if((Cell)Game.map[rec.geX()][rec.geY()] instanceof CharacterCell){
                		if(((CharacterCell) Game.map[rec.geX()][rec.geY()]).getCharacter() instanceof Hero && current instanceof Medic && (current).isSpecialAction()) {
                			target=(Hero) ((CharacterCell)Game.map[rec.geX()][rec.geY()]).getCharacter();
                			current.setTarget(((CharacterCell)Game.map[rec.geX()][rec.geY()]).getCharacter());
                		}
                		else if(((CharacterCell) Game.map[rec.geX()][rec.geY()]).getCharacter() instanceof Hero) {
                			current=(Hero) ((CharacterCell)Game.map[rec.geX()][rec.geY()]).getCharacter();
                			map.setRight(stat());
                		}
                		else {
                			target=((CharacterCell)Game.map[rec.geX()][rec.geY()]).getCharacter();
                			current.setTarget(target);
                			//System.out.print(target);
                		}
                	}
                	//System.out.print(rec.geX()+""+rec.geY());
                	
                });
                
                grid[ rec.geX()][ rec.geY()] = rec.getrec();
                //System.out.print(grid[i/cells][j/cells]);
                rec.getrec().setFill(Color.WHITE);
                rec.getrec().setStroke(Color.BLACK);
                c.getChildren().add(rec.getrec());
                
            }
        }
        
        map.setCenter(c);
        
        VBox nes = new VBox();
        nes.setSpacing(50);
        Label lo=new Label("maheya 2odamak ya yahbel");
        Button attack=new Button("attack");
        Button cure=new Button("cure");
        Button special=new Button("special");
        Button endturn=new Button("End Turn");
        nes.getChildren().addAll(cure,attack,special,endturn);
        attack.setPrefSize(200, 70);
        cure.setPrefSize(200, 70);
        special.setPrefSize(200, 70);
        endturn.setPrefSize(200, 70);
        endturn.setOnAction(e->{
        	try {
        		check();
				Game.endTurn();
				mapset();
				//System.out.print("new turn");
				map.setRight(stat());
				map.setBottom(null);
				check();
				
			} catch (NotEnoughActionsException | InvalidTargetException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
				Alert.Display(e1.toString(), e1.getMessage());
			}
        });
        attack.setOnAction(e->{
        	try {
        		check();
				current.attack();
				//System.out.print(target.getCurrentHp());
				map.setRight(stat());
				if(target.getCurrentHp()==0) {
					semiresh();
				}
				
			} catch (NotEnoughActionsException | InvalidTargetException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
				Alert.Display(e1.toString(), e1.getMessage());
			}
        });
        cure.setOnAction(e->{
        	try {
        		check();
				current.cure();
				Hero c1 =current;
				current=Game.heroes.get(Game.heroes.size()-1);
				semiresh();
				current=c1;
				semiresh();
				map.setRight(stat());
				check();
				
			} catch (NoAvailableResourcesException | InvalidTargetException | NotEnoughActionsException e1) {
				
				e1.printStackTrace();
				Alert.Display(e1.toString(), e1.getMessage());
			}
        });
        special.setOnAction(e->{
        	
        	try {
        		check();
        		if(current instanceof Medic && current.isSpecialAction()==false) {
        			current.setSpecialAction(true);
        			Label();
        			
        		}
        		else if(current instanceof Medic && current.isSpecialAction()==true){
        			current.useSpecial();
        			current.setSpecialAction(false);
        			map.setBottom(null);
        			map.setRight(stat());
        			semiresh();
        			
        			
        		}
        		else {
				current.useSpecial();
				if(current instanceof Explorer) {
					mapset();
				}
				if (current instanceof Medic) {
					
				}}
				check();
				
			} catch (NoAvailableResourcesException | InvalidTargetException e1) {
				
				e1.printStackTrace();
				Alert.Display(e1.toString(), e1.getMessage());
			}
        });
        map.setLeft(nes);
        nes.setAlignment(Pos.CENTER);
        
		
		
		
    	mapset();
		
		
		
		
		
		
		
		
        
    	Image img55 = new Image("n2 front.png");
		Scene scenef=new Scene(map,750,700,Color.LIGHTSKYBLUE);
		scenef.setFill(new ImagePattern(img55));
		
		current=Game.heroes.get(0);
		window.setScene(scenef);
		window.setFullScreen(true);
		window.show();
		
		
		
		scenef.addEventHandler(KeyEvent.KEY_PRESSED, (key) -> {
		      if(key.getCode()==KeyCode.W) {
		          try {
		        	if(Game.map[current.getLocation().x][current.getLocation().y+1]instanceof TrapCell){
						Alert.Display("TRAP!!!!", "you got damaged");
					}
					current.move(Direction.RIGHT);
				
					map.setRight(stat());
				} catch (MovementException | NotEnoughActionsException e) {
					e.printStackTrace();
					Alert.Display(e.toString()	, e.getMessage());
				}
		          semiresh(Direction.UP);
		      }
		      if(key.getCode()==KeyCode.A) {
		          try {
		        	  if(Game.map[current.getLocation().x-1][current.getLocation().y]instanceof TrapCell){
							Alert.Display("TRAP!!!!", "you got damaged");
						}
					current.move(Direction.DOWN);
					map.setRight(stat());
				} catch (MovementException | NotEnoughActionsException e) {
					e.printStackTrace();
					Alert.Display(e.toString(), e.getMessage());
				}
		          semiresh(Direction.LEFT);
		      }
		      if(key.getCode()==KeyCode.S) {
		          try {
		        	if(Game.map[current.getLocation().x][current.getLocation().y-1]instanceof TrapCell){
						Alert.Display("TRAP!!!!", "you got damaged");
					}
					current.move(Direction.LEFT);
					map.setRight(stat());
				} catch (MovementException | NotEnoughActionsException e) {
					e.printStackTrace();
					Alert.Display(e.toString(), e.getMessage());
				}
		          semiresh(Direction.DOWN);
		      }
		      if(key.getCode()==KeyCode.D) {
		          try {
		        	if(Game.map[current.getLocation().x+1][current.getLocation().y]instanceof TrapCell){
						Alert.Display("TRAP!!!!", "you got damaged");
					}
					current.move(Direction.UP);
					map.setRight(stat());
				} catch (MovementException | NotEnoughActionsException e) {
					e.printStackTrace();
					Alert.Display(e.toString(), e.getMessage());
				}
		          semiresh(Direction.RIGHT);
		      }
		});
		
		
		
		
		
		
		
		
	}
	//**********************************************************************************************************************
	public void mapset() {
		for(int i=0;i<15;i++) {
			for(int j=0;j<15;j++) {
				//System.out.println(i+"y"+j);
				Rectangle ric=new Rectangle();
				ric=grid[i][j];
				if (Game.map[i][j].isVisible()) {
					if ((Cell)Game.map[i][j] instanceof CharacterCell) {
						if(((CharacterCell) Game.map[i][j]).getCharacter() instanceof Hero ) {
							ric.setFill(img.image((Hero) ((CharacterCell)Game.map[i][j]).getCharacter()));
						}
						else if(((CharacterCell) Game.map[i][j]).getCharacter() instanceof Zombie) {
							ric.setFill(new ImagePattern(new Image("zombie.png")));
						}
						else {
							ric.setFill(Color.WHITE);
						}
					}
					else if((Cell)Game.map[i][j] instanceof CollectibleCell) {
						if(((CollectibleCell)Game.map[i][j]).getCollectible() instanceof Vaccine) {
							ric.setFill(new ImagePattern(new Image("vaccine.png")));
						}
						else {
					
							ric.setFill(new ImagePattern( new Image("supply.png")));
						}}
					else {
						ric.setFill(Color.WHITE);
					}
				}
				else {
					ric.setFill(Color.BLACK);
				}
			}
			
		}
		
		
		
	}
	//**********************************************************************************************************************

	public static boolean inbound(int x,int y) {
		if(x>14||x<0||y>14||y<0) {
			return false;
		}
		return true;
	}
	//**********************************************************************************************************************
	
	//**********************************************************************************************************************
	public void semiresh() {
		if(current!=null) {
		int x =current.getLocation().x;
		int y =current.getLocation().y;
		for(int f=-1;f<2;f++) {
			for(int k=-1;k<2;k++) {
				Rectangle ric=new Rectangle();
				if (inbound(x+f,y+k)) {
					int i=x+f;
					int j=y+k;
					ric=grid[i][j];
					//System.out.print(i+""+j);
					if ((Cell)Game.map[i][j] instanceof CharacterCell) {
							if(((CharacterCell) Game.map[i][j]).getCharacter() instanceof Hero ) {
							ric.setFill(img.image((Hero) ((CharacterCell)Game.map[i][j]).getCharacter()));
							
						}
						else if(((CharacterCell) Game.map[i][j]).getCharacter() instanceof Zombie) {
							Image imgz = new Image("zombie.png");
							ric.setFill(new ImagePattern(imgz));
						}
						else {
							
							ric.setFill(Color.WHITE);
						}
					}
					else if((Cell)Game.map[i][j] instanceof CollectibleCell) {
						if(((CollectibleCell)Game.map[i][j]).getCollectible() instanceof Vaccine) {
							Image imgz = new Image("vaccine.png");
							
						
							//System.out.println("zombie!!");
							ric.setFill(new ImagePattern(imgz));
						}
						else {
							Image imgz = new Image("supply.png");
							
						
							//System.out.println("zombie!!");
							ric.setFill(new ImagePattern(imgz));
						}}
						
					
					
					else {
						
					

						ric.setFill(Color.WHITE);
					}
				}
			}
		}}
		check();
		
		
	}
	public void semiresh(Direction d) {
		if(current!=null) {
		int x =current.getLocation().x;
		int y =current.getLocation().y;
		for(int f=-1;f<2;f++) {
			for(int k=-1;k<2;k++) {
				Rectangle ric=new Rectangle();
				if (inbound(x+f,y+k)) {
					int i=x+f;
					int j=y+k;
					ric=grid[i][j];
					//System.out.print(i+""+j);
					if ((Cell)Game.map[i][j] instanceof CharacterCell) {
							if(((CharacterCell) Game.map[i][j]).getCharacter() instanceof Hero ) {
							ric.setFill(img.image((Hero) ((CharacterCell)Game.map[i][j]).getCharacter(),d));
							//System.out.print("Hero!!!");
						}
						else if(((CharacterCell) Game.map[i][j]).getCharacter() instanceof Zombie) {
							Image imgz = new Image("zombie.png");
							ric.setFill(new ImagePattern(imgz));
						}
						else {
							ric.setFill(Color.WHITE);
						}
					}
					else if((Cell)Game.map[i][j] instanceof CollectibleCell) {
						if(((CollectibleCell)Game.map[i][j]).getCollectible() instanceof Vaccine) {
							Image imgz = new Image("vaccine.png");//System.out.println("zombie!!");
							ric.setFill(new ImagePattern(imgz));
						}
						else {
							Image imgz = new Image("supply.png");	
							ric.setFill(new ImagePattern(imgz));
						}}
						
					
					
					else {
						
					

						ric.setFill(Color.WHITE);
					}
				}
			}
		}}
		check();
		
		
	}
	/*public VBox stats() {
		VBox stat=new VBox();
		for(int i=0;i<Game.heroes.size();i++) {
			
		}
	}*/
	//**********************************************************************************************************************
	public VBox stat() {
		
		VBox ne=new VBox();
		for(int i=0;i<Game.heroes.size();i++) {
			/*Text text=new Text((String)(Game.heroes.get(i).getName()+"\n currentHP" +
					Game.heroes.get(i).getCurrentHp())+"\n"+Game.heroes.get(i).getClass()+"\n AttackDMG"+Game.heroes.get(i).getAttackDmg()+
					"\n Actions"+Game.heroes.get(i).getMaxActions()+":"+Game.heroes.get(i).getActionsAvailable()+
					"\n Supplies"+Game.heroes.get(i).getSupplyInventory().size()+
					"\n Vaccinees"+Game.heroes.get(i).getVaccineInventory().size());*/
			
			Button n4 =new Button(((String)(Game.heroes.get(i).getName()+"\n currentHP" +
					Game.heroes.get(i).getCurrentHp())+"\n"+Game.heroes.get(i).getClass()+"\n AttackDMG"+Game.heroes.get(i).getAttackDmg()+
					"\n Actions"+Game.heroes.get(i).getMaxActions()+":"+Game.heroes.get(i).getActionsAvailable()+
					"\n Supplies"+Game.heroes.get(i).getSupplyInventory().size()+
					"\n Vaccinees"+Game.heroes.get(i).getVaccineInventory().size()));
			
			Image img4 = img.imag(Game.heroes.get(i));
		    ImageView view4 = new ImageView(img4);
		    view4.setFitHeight(80);
		    view4.setPreserveRatio(true);
		    n4.setPrefSize(350, 130);
		    n4.setGraphic(view4);
		    Hero s =Game.heroes.get(i);
			n4.setOnAction(e ->{
				for(int k=0;k<n.size();k++) {
					n.get(k).setStyle("-fx-background-color: #eeeeee");
					
				}
				current=s;
				n4.setStyle("-fx-background-color: #00ff00");
				} );
			if(Game.heroes.get(i)==current) {
				n4.setStyle("-fx-background-color: #00ff00");
			}
			
			
			StackPane stackPane = new StackPane(n4);
			//stats.add(stackPane);
			n.add(n4);
			ne.getChildren().add(stackPane);
		}
		return ne;
				
		}
	public static void end(String localizedMessage, String message) {
		Stage Window =new Stage();
		Window.initModality(Modality.APPLICATION_MODAL);
		Window.setTitle(localizedMessage);
		Window.setMinWidth(400);
		Window.setMinHeight(200);
		Label text =new Label(message);
		Button n1=new Button("Good Bye!");
		n1.setOnAction(e->{
			
			window.close();
			Window.close();
		});
		VBox mid=new VBox();
		mid.setAlignment(Pos.CENTER);
		mid.getChildren().addAll(text,n1);
		Scene n=new Scene(mid,100,50);
		n.getFill();
		Window.setScene(n);
		Window.showAndWait();
		
	}
public void check() {
		
		if(Game.checkGameOver()) {
		if (Game.checkWin()) {
			end("WINN","YOU WIN" +"\n"+"NO MORE ACTION TO BE TAKEN");
		}
		else {
			end("GAME OVER","YOU LOSE" +"\n"+"NO MORE ACTION TO BE TAKEN");
		}
	}}
	public void Label() {
		Label te=new Label("press on the adjacent character to heal and press special again;)");
		
		te.setFont(Font.font(30));
		te.setAlignment(Pos.CENTER);
		map.setBottom(te);
	}
	
	
		
		
	
	//**********************************************************************************************************************

	@Override
	public void handle(ActionEvent arg0) {
		// TODO Auto-generated method stub
		
	}

}
