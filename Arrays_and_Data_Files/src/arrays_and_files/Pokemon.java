package arrays_and_files;

public class Pokemon {
	
	private int number;
	private String name;
	private String type_1;
	private String type_2;
	private int HP;
	private int attack;
	private int defense;
	private int speed;
	private String image_link;
	private String description;
	
	
	public Pokemon(int number, String name, String type_1, String type_2, int hP, int attack, int defense, int speed,
			String image_link, String description) {
		super();
		this.number = number;
		this.name = name;
		this.type_1 = type_1;
		this.type_2 = type_2;
		this.HP = hP;
		this.attack = attack;
		this.defense = defense;
		this.speed = speed;
		this.image_link = image_link;
		this.description = description;
	}
	
	public Pokemon() {
		super();
		this.number = 999;
		this.name = "Data";
		this.type_1 = "Android";
		this.type_2 = "Soong";
		this.HP = 9999;
		this.attack = 9999;
		this.defense = 9999;
		this.speed = 9999;
		this.image_link = "Yes";
		this.description = "The default Pokemon. Which is not, in fact, a Pokemon. I am an android. My name is Data, from Star Trek. If you are seeeing me, an error has occured.";
	}


	public int getNumber() {
		return number;
	}


	public void setNumber(int number) {
		this.number = number;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getType_1() {
		return type_1;
	}


	public void setType_1(String type_1) {
		this.type_1 = type_1;
	}


	public String getType_2() {
		return type_2;
	}


	public void setType_2(String type_2) {
		this.type_2 = type_2;
	}


	public int getHP() {
		return HP;
	}


	public void setHP(int hP) {
		HP = hP;
	}


	public int getAttack() {
		return attack;
	}


	public void setAttack(int attack) {
		this.attack = attack;
	}


	public int getDefense() {
		return defense;
	}


	public void setDefense(int defense) {
		this.defense = defense;
	}


	public int getSpeed() {
		return speed;
	}


	public void setSpeed(int speed) {
		this.speed = speed;
	}


	public String getImage_link() {
		return image_link;
	}


	public void setImage_link(String image_link) {
		this.image_link = image_link;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}
	
	//AI assisted toString. Got so mad over it last time I asked it how to make a toString to convert all data to a convenient string.
	@Override
    public String toString() {
        return String.format(
            "#%03d | %-15s | Types: %-8s / %-8s | HP: %3d | ATK: %3d | DEF: %3d | SPD: %3d | IMG: %s | %s",
            number, name, type_1, (type_2 != null ? type_2 : "None"),//checks if second type exists. replaces with "None" if not.
            HP, attack, defense, speed, image_link, description
        );
    }
	

}
