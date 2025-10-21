package toys;

import java.util.Scanner;

public class PoweredAssent {
	static class Vec {
		double x,y;

		public Vec(double x, double y) {
			this.x = x;
			this.y = y;
		}
		 public Vec add(Vec v) {
			 return new Vec(x+v.x,y+v.y);
		 }
		 public Vec sub(Vec v) {
			 return new Vec(x-v.x,y-v.y);
		 }
		 public Vec mul(double m) {
			 return new Vec(m*x,m*y);	 
		 }
		 public double angle() {
			 return Math.atan2(y, x);
		 }
		 public double length() {
			 return Math.hypot(x, y);
		 }
		 public String toString() {
			 return "["+x+","+y+"]";
		 }
		
	}
	static class AssentCurve {
		double initialSpeed;
		double P;
		double g;
		int n;
		Vec points[];
		Vec velocities[];
		Vec accelerations[];
		double angles[];
		double times[];
		
		public double finalTime() {
			return times[n];
		}
		
		public AssentCurve(double initialSpeed, final double p, double g, Vec[] points) {
			super();
			this.initialSpeed = initialSpeed;
			P = p;
			this.g = g;
			this.points = points;
			this.n = points.length-1;
			angles = new double[n+1];
			times = new double[n+1];
			times[0] = 0.0;
			accelerations = new Vec[n+1];
			velocities = new Vec[n+1];
			angles[n]= Double.NaN;
			accelerations[n] = new Vec(Double.NaN,Double.NaN);
		}

		public void calculate() {
			for(int i=0;i<n;++i) {
				angles[i] = points[i+1].sub(points[i]).angle();
				double sin = Math.sin(angles[i]);
				double cos = Math.cos(angles[i]);
				if(i==0) {
					velocities[0] = new Vec(cos,sin).mul(initialSpeed);
				}
				accelerations[i] = new Vec(cos,sin).mul(P-g*sin);
				double u = velocities[i].length();
				Vec U = new Vec(cos,sin).mul(u);
				double a = accelerations[i].length();
				double a2 = P-g*sin;
				double d = (points[i+1].sub(points[i])).length();
				double t = (-u+Math.sqrt(u*u+2*a*d))/a;
				double d2 = u*t + a*t*t/2;
				times[i+1] = times[i]+t;
				velocities[i+1] = U.add(accelerations[i].mul(t));
				Vec posn = points[i].add(U.mul(t)).add(accelerations[i].mul(t*t/2));
				if(posn.sub(points[i+1]).length() > 1e-6) {
					System.out.println("Error in calc "+posn+" expected "+points[i+1]);
				}
			}
			angles[n] = angles[n-1];
			double sin = Math.sin(angles[n]);
			double cos = Math.cos(angles[n]);
			accelerations[n] = new Vec(cos,sin).mul(P-g*sin);
		
		}

		public String toString() {
			StringBuilder sb = new StringBuilder();
			for(int i=0;i<=n;++i) {
				sb.append(String.format("p [%5.3f,%5.3f] v [%5.3f,%5.3f] a [%5.3f,%5.3f] th %5.3f t %5.3f%n",
					points[i].x,points[i].y,velocities[i].x,velocities[i].y,
					accelerations[i].x,accelerations[i].y,angles[i],times[i]));
			}
//			sb.append(String.format("p [%5.3f,%5.3f] v [%5.3f,%5.3f] a [%5.3f,%5.3f] th %5.3f t %5.3f%n",
//					points[n].x,points[n].y,velocities[n].x,velocities[n].y,
//					0.0,0.0,0.0,times[n]));
			return sb.toString();
		}
		
	}
	


	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		Scanner sc2 = new Scanner(System.in);
		String s2 = sc2.nextLine();
		String s3 = sc.nextLine();
		sc2.close();
		sc.close();
		System.out.println(s3);
		System.out.println(s2);
		System.out.println(s1);
		
		double g = 10;
		double p = 10;
		double is = 5.0;
		double minTime = Double.MAX_VALUE;
		AssentCurve best=null;
		for(double h1=-0.5;h1<=1.0;h1+=0.1) {
			for(double h2=-0.5;h2<=1.0;h2+=0.1) {
		for(double h3=-0.5;h3<=1.0;h3+=0.1) {
			Vec points[] = new Vec[5];
			points[0] = new Vec(0.0,0.0);
			points[1] = new Vec(0.25,h1);
			points[2] = new Vec(0.50,h2);
			points[3] = new Vec(0.75,h3);
			points[4] = new Vec(1.0,1.0);
			AssentCurve ac = new AssentCurve(is,p,g,points);
			ac.calculate();
			if(ac.finalTime()<minTime) {
				best = ac;
				minTime = ac.finalTime();
			}
		}}}
		System.out.println(best.toString());
	}
}
