public class SimulatedActivity extends Thread {

	public SimulatedActivity(int t) {
		current = 0;
		target = t;
	}

	public int getTarget() {
		return target;
	}

	public int getCurrent() {
		return current;
	}

	public void run() {
		while (current < target && !interrupted()) {
			try {
				sleep(100);
			} catch (InterruptedException e) {
				return;
			}
			current++;
		}
	}

	private int current;
	private int target;
}
