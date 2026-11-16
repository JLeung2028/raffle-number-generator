
public class Entry {
	private String name;
	private int raffleNumber;
	
	public Entry(String name, int raffleNumber) {
		this.name = name;
		this.raffleNumber = raffleNumber;
	}
	
	public int getRaffleNumber () {
		return raffleNumber;
	}
	
	public String getName () {
		return name;
	}
}
