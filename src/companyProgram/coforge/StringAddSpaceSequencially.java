package companyProgram.coforge;

public class StringAddSpaceSequencially {
	
public static void main(String[] args) {


	String input = "coforgebangloreindia";
	//output =c of org eban glore india
	int startIndex=0;
	int endIndex = 1;
	StringBuilder sb=new StringBuilder();
	for (int i = 0; i < input.length(); i++) {
		String subStr=input.substring(startIndex,endIndex);
		sb.append(subStr+" ");
		startIndex=endIndex;
		endIndex=endIndex+subStr.length()+1;
		if(endIndex>input.length()) {
			sb.append(input.substring(startIndex));
			break;
		}
	}
	System.out.println(sb);

}

}
