package com.ui.pages;

public class IplTeam {
	private String pos;
	private String name;
	private double nrr;
	private int points;
	
	

	public IplTeam() {
	}



	public IplTeam(String pos, String name, double nrr, int points) {
		super();
		this.pos = pos;
		this.name = name;
		this.nrr = nrr;
		this.points = points;
	}



	public String getPos() {
		return pos;
	}



	public void setPos(String pos) {
		this.pos = pos;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public double getNrr() {
		return nrr;
	}



	public void setNrr(double nrr) {
		this.nrr = nrr;
	}



	public int getPoints() {
		return points;
	}



	public void setPoints(int points) {
		this.points = points;
	}



	@Override
	public String toString() {
		return "IplTeam [pos=" + pos + ", name=" + name + ", nrr=" + nrr + ", points=" + points + "]";
	}
	
	
	
	
	

}
