package MockGroTechInterview;

public class Count_Char_Digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String st = "su@rya123456789#!1";
		int alphabetsCount=0,digitCount=0,symbolCount=0;
		
		for(int i=0;i<st.length();i++)
		{
			if(st.charAt(i)>=48 && st.charAt(i)<=57)
			{
				digitCount++;
			}
			else if(st.charAt(i)>=65 && st.charAt(i)<=90 || st.charAt(i)>=97 && st.charAt(i)<=122)
			{
				alphabetsCount++;
			}
			else
			{
				symbolCount++;
			}
		}
		System.out.print("alphabetsCount/n"+alphabetsCount +"  digitCount  "+digitCount +"  symbolCount "+symbolCount);
	}

}
