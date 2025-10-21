package toys;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class SphericalCake {

	public static class Vec3 {
		final double x, y, z;

		public Vec3(double x, double y, double z) {
			super();
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public Vec3 add(Vec3 u) {
			return new Vec3(x + u.x, y + u.y, z + u.z);
		}

		public Vec3 sub(Vec3 u) {
			return new Vec3(x - u.x, y - u.y, z - u.z);
		}

		public double dot(Vec3 u) {
			return x * u.x + y * u.y + z * u.z;
		}

		public Vec3 cross(Vec3 u) {
			return new Vec3(y * u.z - z * u.y, z * u.x - x * u.z, x * u.y - y * u.x);
		}

		public Vec3 scale(double s) {
			return new Vec3(s * x, s * y, s * z);
		}

		public double norm() {
			return Math.sqrt(x * x + y * y + z * z);
		}

		@Override
		public String toString() {
			return "[" + x + "," + y + "," + z + "]";
		}
	}

	public static class Plane {
		final Vec3 n;
		final double d;

		public Plane(Vec3 n, double d) {
			super();
			this.n = n;
			this.d = d;
		}

		public Plane(Vec3 u, Vec3 v, Vec3 w) {
			super();
			var a = v.sub(u);
			var b = v.sub(w);
			this.n = a.cross(b);
			this.d = n.dot(w);

		}

		public double distance(Vec3 p) {
			return n.dot(p) - d;
		}
	}

	public static class PlaneSet {
		final Plane[] planes;

		public PlaneSet(Plane[] planes) {
			super();
			this.planes = planes;
		}

		public BitSet sides(Vec3 p) {
			BitSet bs = new BitSet(planes.length);
			int n = 0;
			for (Plane pl : planes) {
				bs.set(n, pl.distance(p) > 0);
				n++;
			}
			return bs;
		}
	}

	public static void main(String[] args) {

//		Vec3 p = (new Vec3( 1, 1, 1)).scale(1/Math.sqrt(3));
//		Vec3 q = (new Vec3( 1,-1,-1)).scale(1/Math.sqrt(3));
//		Vec3 r = (new Vec3(-1, 1,-1)).scale(1/Math.sqrt(3));
//		Vec3 s = (new Vec3(-1,-1, 1)).scale(1/Math.sqrt(3));

		int max = 0;
		for (int j = 0; j < 1000; j++) {
			Vec3 p, q, r, s, t, u;

			p = randomPointOnSphere();
			q = randomPointOnSphere();
			r = randomPointOnSphere();
			s = randomPointOnSphere();
			t = randomPointOnSphere();
			u = randomPointOnSphere();
			
//			p = new Vec3(0.6600801845479086,0.6869711314154687,-0.30391580177567223);
//			q = new Vec3(-0.6742366761765076,0.2313361847060117,-0.7013476129168197);
//			r = new Vec3(-0.8789050674102742,-0.3717939839957966,-0.2988228839046215);
//			s = new Vec3(0.9879797851453394,0.042649965664021676,-0.14858305614378411);
//			t = new Vec3(0.8383618329421019,0.132699442805733,-0.528715703327419);
//			u = new Vec3(0.0903238706028592,-0.8855515286586693,-0.4556754201069133);


			Plane p1 = new Plane(p, q, r);
			Plane p2 = new Plane(p, q, s);
			Plane p3 = new Plane(p, r, s);
			Plane p4 = new Plane(q, r, s);

			Plane p5 = new Plane(p, q, t);
			Plane p6 = new Plane(p, r, t);
			Plane p7 = new Plane(p, s, t);
			Plane p8 = new Plane(q, r, t);
			Plane p9 = new Plane(q, s, t);
			Plane p10 = new Plane(r, s, t);
			
			Plane p11 = new Plane(p, q, u);
			Plane p12 = new Plane(p, r, u);
			Plane p13 = new Plane(p, s, u);
			Plane p14 = new Plane(p, t, u);

			Plane p15 = new Plane(q, r, u);
			Plane p16 = new Plane(q, s, u);
			Plane p17 = new Plane(q, t, u);
			
			Plane p18 = new Plane(r, s, u);
			Plane p19 = new Plane(r, t, u);
			Plane p20 = new Plane(s, t, u);
			

//			PlaneSet ps = new PlaneSet(new Plane[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10});
			PlaneSet ps = new PlaneSet(new Plane[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10,
					p11, p12, p13, p14, p15, p16, p17, p18, p19, p20 });
			Map<BitSet, Integer> map = new HashMap<>();

			for (int i = 0; i < 1000000; i++) {
				double x = Math.random() * 2 - 1;
				double y = Math.random() * 2 - 1;
				double z = Math.random() * 2 - 1;
				Vec3 v = new Vec3(x, y, z);
				if (v.norm() > 1.0) {
					continue;
				}
				BitSet bs = ps.sides(v);
				map.merge(bs, 1, (a, b) -> a + b);
			}
			if (map.size() > max) {
				max = map.size();
				System.out.println(map.size());
				System.out.println(p);
				System.out.println(q);
				System.out.println(r);
				System.out.println(s);
				System.out.println(t);
				System.out.println(u);
			}
		}
	}

	public static Vec3 randomPointOnSphere() {
		Vec3 p;
		double x = Math.random() * 2 - 1;
		double y = Math.random() * 2 - 1;
		double z = Math.random() * 2 - 1;
		Vec3 v = new Vec3(x, y, z);
		p = v.scale(1.0 / v.norm());
		return p;
	}
}
