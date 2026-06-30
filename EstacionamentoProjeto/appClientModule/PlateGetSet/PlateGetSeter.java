package PlateGetSet;


import java.sql.Timestamp;
public class PlateGetSeter {
	private int id;
	private String Namep;
	private  Timestamp EntryHour;
	private  Timestamp LeftHour;
	public PlateGetSeter(String Namep) {
		this.Namep = Namep;
}

	public int getId() {
		return id;
}

	public void setId(int id) {
		this.id = id;
}

	public String getNamep() {
		return Namep;
}

	public void setNamep(String namep) {
		Namep = namep;
}

	public Timestamp getEntryHour() {
		return EntryHour;
	}

	public void setEntryHour(Timestamp horarioEntrada) {
		EntryHour = horarioEntrada;
	}

	public Timestamp getLeftHour() {
		return LeftHour;
	}

	public void setLeftHour(Timestamp leftHour) {
		LeftHour = leftHour;
	}

	public boolean isEstacionado() {
		return LeftHour == null;
	}


	
}
