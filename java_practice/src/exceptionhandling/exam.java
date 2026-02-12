package exceptionhandling;

public class exam {
	
	    private static long sessionStartTime;
	    private static int activeLogins = 0;
	    private static int openTabs = 0;
	    
	    public static void login() {
	        sessionStartTime = System.currentTimeMillis();
	        activeLogins++;
	        openTabs++;
	        System.out.println("User logged in at " + sessionStartTime);
	    }
	    
	public static void checklogin ()throws MultipleLoginDetectedException{
		
		if(activeLogins>1) {
			
			throw new MultipleLoginDetectedException("more than one login detected");
		}
		
	}
	
	public static void checktime ()throws ExamTimeExpiredException{
		
		long ct = System.currentTimeMillis();
		long pt = sessionStartTime-ct / (1000*60);
		if(pt>1) {
			throw new ExamTimeExpiredException("session time expired exam auto submitted");
		}
	}
	
	public static void checktab ()throws SecurityViolationException{
       if(openTabs>3) {
			
			throw new SecurityViolationException("multiple tabs detected");
		}
	}
	public static void main(String[] args) {
		exam q = new exam();
		
		try {
			q.login();
			Thread.sleep(61000);
			q.checklogin();
			q.checktime();
			q.checktab();
			
		}
		 catch (MultipleLoginDetectedException e) {
	            System.out.println("LOGIN ERROR: " + e.getMessage());
	        }
	        catch (SecurityViolationException e) {
	            System.out.println("SECURITY ERROR: " + e.getMessage());
	        }
	        catch (ExamTimeExpiredException e) {
	            System.out.println(e.getMessage());
	        }
		    catch (InterruptedException e) {
            e.printStackTrace();
        }
		finally {
			System.out.println("session ended");
		}
		
	}
	
	
}
