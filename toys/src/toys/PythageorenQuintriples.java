package toys;

public class PythageorenQuintriples {
	static final int MAX=20;
	public static void main(String[] args) {

		int x=3,y=3,z=3;
		x += ++x;
		y += y++;
		z = z++ + z;
		System.out.println(x);
		System.out.println(y);
		System.out.println(z);
		
		boolean done[][][] = new boolean[MAX][MAX][MAX]; 
		for(int i=1;i<MAX;++i) {
			for(int j=i;j<MAX;++j) {
				for(int k=j;k<MAX;++k) {
					if(done[i][j][k]) continue;
					int sqr = i*i+j*j+k*k;
					double val = Math.sqrt(sqr);
					int ival = (int) val;
					if(ival *ival ==sqr) {
						System.out.printf("%d^2+%d^2+%d^2=%d^2%n",i,j,k,ival);
					}
					int mul=2;
					while(mul*k<MAX) {
						done[i*mul][j*mul][k*mul]=true;
						++mul;
					}
				}
			}
		}
	

	}

}
