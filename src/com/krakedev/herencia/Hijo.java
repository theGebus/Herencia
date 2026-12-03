package com.krakedev.herencia;

public class Hijo extends Padre {

	private int juguetes;
	




	public Hijo(int virtudes, int defectos,int juguetes) {
		super(virtudes, defectos,"Daniel");
		this.juguetes = juguetes;
	}
	
	public String toString() {
		return "defectos: "+getDefectos()+"  "+"Virtudes: "+getVirtudes()+"Jueguetes: "+juguetes;
	}
	
	//==============Get y Set=============
	
	public int getJuguetes() {
		return juguetes;
	}



	public void setJuguetes(int juguetes) {
		this.juguetes = juguetes;
	}
	
	//====================Metodos===============
	@Override
	public void ahorrar(double monto) {
	    setTotalAhorrado(getTotalAhorrado() + (monto * 0.5));
	}
	

}
