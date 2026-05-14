package com.hybrid.framework.Practice;

import java.util.HashMap;
import java.util.Map;

public class MapTraverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<Integer,String> neMap = new HashMap<>();
		
		neMap.put(1, "Pinky");
		neMap.put(2, "Ma'am");
		
		for(Map.Entry<Integer,String>entry:neMap.entrySet())
		{
			System.out.println("Key value "+entry.getKey()+" "+entry.getValue());

		}

	}

}
