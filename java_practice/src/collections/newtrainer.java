package collections;

import java.util.Comparator;

public class newtrainer  implements Comparator<trainer> {
	@Override
	public int compare(trainer o1, trainer o2) {
		// TODO Auto-generated method stub
		return o1.id-o2.id;
	}
}
