package svpcet;
class Boxs<T,U>{
	private T value;
	private U name;
	public void setValue(T value,U name) {
		this.value=value;
		this.name=name;
	}
	public T getValue() {
		return value;
	}
	public U getname() {
		return name;
	}
}
public class List5 {
public static void main(String[] args) {
	Boxs<Integer,String> b1=new Boxs<>();
	b1.setValue(100,"Padma");
	System.out.println(b1.getValue());
	Boxs<String,Integer> b2=new Boxs<>();
	b2.setValue("Padma",101);
	System.out.println(b2.getValue());
}
}