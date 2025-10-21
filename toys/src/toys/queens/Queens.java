package toys.queens;

public class Queens {

	static class Regeim {
		int nrows;
		boolean[][] rows;
		public Regeim(boolean[] row ) {
			super();
			this.nrows = 1;
			rows = new boolean[nrows][];
			rows[0] = row;
		}
		
		public Regeim(Regeim l, Regeim r) {
			super();
			this.nrows = l.nrows + r.nrows;
			rows = new boolean[nrows][];
			System.arraycopy(l.rows, 0, rows, 0, l.nrows);
			System.arraycopy(r.rows, 0, rows, l.nrows, r.nrows);
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
