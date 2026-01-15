
public class EncrypterSmith {
	
	static String encrypt(int n, int p, String message) {
		String encrypted = new String();
		int length = message.length();
		for(int i = 0; i < n; i++)
		{
			encrypted = encrypted + message.charAt(i);
		}
		int[] ascii = new int[length];
		for(int j = 0; j < message.length(); j++)
		{
			char character = encrypted.charAt(j);
	        int transformed = (int) character + p;
	        ascii[j] = transformed;
		}
		return encrypted;
		}
		 public static void ASCIIToString(String args[]){
		        int ascii[] = null;
		        String str =null;
		        for(int i = 0; i < ascii.length; i++){
		            str = Character.toString((char)i);
		            System.out.println(str);
		        }
		        public static void findKey(encryptedMessage){
		        for (n in [-9, 9])
		        		for p in [-4, 4]
		        		decstr = decrypt(n, p, encryptedMessage);
		        		if lowercase(decstr[0-2]) == "bug" key was found; break;
		        
		
	}
}
