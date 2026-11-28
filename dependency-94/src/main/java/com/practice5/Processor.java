package com.practice5;

public class Processor {
	String processorName;
	int cores;
	double speed;

	public Processor(String processorName, int cores, double speed) {
		this.processorName = processorName;
		this.cores = cores;
		this.speed = speed;
	}

	public String displayProcessor() {
		return "processorName : " + processorName + "\nCores : " + cores + "\nSpeed : " + speed + "GHz";
	}
}
