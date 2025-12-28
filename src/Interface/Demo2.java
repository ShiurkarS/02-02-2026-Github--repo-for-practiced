package Interface;

import net.bytebuddy.agent.builder.AgentBuilder.CircularityLock.Default;

public interface Demo2 {
	
	void M4();
	void M5();
	
    default void M11() {//Default methods enable you to add new functionality to existing interfaces 
    	
    	System.out.println("HI from M11");
    }


}
