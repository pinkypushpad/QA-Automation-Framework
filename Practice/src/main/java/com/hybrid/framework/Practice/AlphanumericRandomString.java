package com.hybrid.framework.Practice;

import org.apache.commons.lang3.RandomStringUtils;

public class AlphanumericRandomString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Here JAva.common Util pkg having RandomStringUtils class which having random method
		String reqString = RandomStringUtils.random(6,"0123456789qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM");
		System.out.println("Requested String--------"+reqString);

	}

}
