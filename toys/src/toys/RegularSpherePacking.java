package toys;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class RegularSpherePacking {

	public static double maxDistanceForCenter(double x, double y, double z) {
			return Math.sqrt( x*x + y*y + z*z) + 1;
	}

	public static void main(String[] args) {
		Map<Integer,Integer> matches = new TreeMap<>();
		
		double[] v1 = {2,0,0};
		double[] v2 = {1,Math.sqrt(3),0};
		double[] v3 = {1,1/Math.sqrt(3),2*Math.sqrt(2.0/3)};

		int[] counts = new int[100];
		int[] c2 = new int[100];
		for(int i=-200;i<=200;++i) {
			for(int j=-200;j<=200;++j) {
				for(int k=-200;k<=200;++k) {
					double x = v1[0]*i + v2[0]*j + v3[0]*k;
					double y = v1[1]*i + v2[1]*j + v3[1]*k;
					double z = v1[2]*i + v2[2]*j + v3[2]*k;
					
					double dist = maxDistanceForCenter(x,y,z);
					int idist = (int) Math.ceil(dist);
					
//					if(idist==2) System.out.printf("%d %d %d (%4.2f %4.2f %4.2f) %4.2f%n",i,j,k,x,y,z,dist);
					if(idist<100)	{
						++counts[idist];
					int idist2 = (int) Math.ceil(dist *1000);
					
					Integer val = matches.get(idist2);
					if(val!=null) {
						matches.put(idist2,val+1);
					}
					else {
						matches.put(idist2,1);		
					}
					}
				}
			}
			//System.out.println(matches.size());
		}

		for(Entry<Integer, Integer> ent:matches.entrySet()) {
			System.out.printf("%f\t%d%n", ent.getKey()/1000.0,ent.getValue());
		}

		int tot=0;
		for(int i=0;i<100;++i) {
			tot += counts[i];
			System.out.printf("%d\t%d\t%d%n", i,counts[i],tot);
		}
	}
}
