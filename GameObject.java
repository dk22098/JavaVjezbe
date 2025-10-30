// Radili: Darko Karađinović FIST 22/098 i Elena Božarić 24/070 FIST
package zadatakZaOcjenu;

import java.util.*;




public class GameObject {
	private int x;
	private int y ;
	private int width;
	private int height;
	
	public GameObject(  int x,int y, int width,int height) {
	    if (width <= 0 || height <= 0) {
            System.out.println("dimenzije moraju biti veće od nule.");
        }
	    this.x = x;
	    this.y = y;
	    this.width = width;
	    this.height = height;
	}

	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}
	
	
	  public boolean collision(Player p, Enemy e) {
	        return p.getX() < e.getX() + e.getWidth() &&
	               p.getX() + p.getWidth() > e.getX() &&
	               p.getY() < e.getY() + e.getHeight() &&
	               p.getY() + p.getHeight() > e.getY();
	    }
	    
	    @Override
	    public String toString() {
	        return ("GameObject @ (" + x + "," + y + ") " + width + "x" + height);
	    }

	    //da ispisemo poziciju i dimenzije 
	   
	   
	    
	    
	    class Player extends GameObject {
	    	
	        private String name;
	        private int health;

	        public Player(int x, int y, int width, int height, String name, int health) {
	        	super(x, y, height, width);
	            this.name = (name == null || name.trim().isEmpty()) ? "nepoznat" : name.trim();
	            if (health < 0) this.health = 0;
	            else if (health > 100) this.health = 100;
	            else this.health = health;
	        }
	        
	        public String getname() {
	            return name;
	        }

	        public int gethealth() {
	            return health;
	        }
	        
	        @Override
	        public String toString() {
	            return "Player[" + name + "] @ (" + x + ","+ y + ") " + width +"x" + height + " HP=" + 85;
	        }
	        	
	    }
   
	    
	    
	    
	    class Enemy extends GameObject {
	    	
	        private String type;
	        private int health;
	        private int damage;

	        public Enemy(int x, int y, int width, int height, String type, int health) {
	        	super(x, y, height, width);
	            this.type = (type == null || type.trim().isEmpty()) ? "nepoznat" : type.trim();
	            if (health < 0) this.health = 0;
	            else if (health > 100) this.health = 100;
	            else this.health = health;
	            if (damage < 0) this.damage = 0;
	            else if (damage > 100) this.damage = 100;
	            else this.damage = damage;
	        }
	        
	        
	        
	        
	        public String gettype() {
	            return type;
	        }
	        
	        public int gethealth() {
	            return health;
	        }
	        


	public static void main(String[] args) {

	}

}