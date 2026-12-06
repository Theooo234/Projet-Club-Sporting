
public class test_adherent {

	public static void main(String[] args) {
	        
		Adherent a1 = new Adherent("Martin", "Thomas");
		Adherent a2 = new Adherent("Dubois", "Marie");
		System.out.println(a1);
		System.out.println(a2);
		
        System.out.println(a1.getId());    
        System.out.println(a1.getNom());    
        System.out.println(a1.getPrenom()); 
        
        Adherent a3 = a1;                  
        System.out.println(a1.equals(a2));   
        System.out.println(a1.equals(a3));   
        System.out.println(a1.equals(null));
        
        Activite foot = new ActiviteCollective("Football", "Match du jeudi", 11);
        Activite yoga = new ActiviteIndividuelle("Yoga", "Détente", "Tapis");
        System.out.println(foot);
        System.out.println(yoga); 
        
  

	}
}
