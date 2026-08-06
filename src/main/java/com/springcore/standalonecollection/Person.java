package com.springcore.standalonecollection;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Person {
	private List<String> freainds;
	private Map<String, Integer> feestructure;
	private Properties properties;

	public List<String> getFreainds() {
		return freainds;
	}

	public void setFreainds(List<String> freainds) {
		this.freainds = freainds;
	}

	public Map<String, Integer> getFeestructure() {
		return feestructure;
	}

	public void setFeestructure(Map<String, Integer> feestructure) {
		this.feestructure = feestructure;
	}

	public Properties getProperties() {
		return properties;
	}

	public void setProperties(Properties properties) {
		this.properties = properties;
	}

	@Override
	public String toString() {
		return "Person [freainds=" + freainds + ", feestructure=" + feestructure + ", properties=" + properties + "]";
	}

	

}
