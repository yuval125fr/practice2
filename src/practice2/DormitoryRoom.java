package practice2;

enum RoomType{shared, private_room, department}
public class DormitoryRoom {
	String Dorms_name;
	RoomType room;
	double price;
	
	public void SetDorms(String Dorms_name) {
		this.Dorms_name=Dorms_name;
	}
	public String GetDorms(String Dorms_name) {
		return Dorms_name;
	}
	public void SetRoomType(RoomType room) {
		this.room=room;
	}
	public RoomType GetRoomType(RoomType room) {
		return room;
	}
	public void SetPrice(double price)throws IllegalArgumentException{
		if(price<0) {
			throw new IllegalArgumentException("the price cant be negative");
		}
		this.price=price;
	}
	public double GetPrice(double price) {
		return price;
	}
	public DormitoryRoom(String Dorms_name,RoomType room,double price) {
		SetDorms(Dorms_name);
		SetRoomType(room);
		SetPrice(price);
	}
	public String toString() {
		return("Dorms name: "+Dorms_name+" room type: "+room+" price: "+price);
	}

}
