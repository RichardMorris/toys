package toys;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class CircularArea {

	public static class Vec2 {
		final double x, y;

		public Vec2(double x, double y) {
			super();
			this.x = x;
			this.y = y;
		}

		public Vec2 add(Vec2 u) {
			return new Vec2(x + u.x, y + u.y);
		}

		public Vec2 sub(Vec2 u) {
			return new Vec2(x - u.x, y - u.y);
		}

		public double dot(Vec2 u) {
			return x * u.x + y * u.y;
		}

//		public Vec3 cross(Vec3 u) {
//			return new Vec3(y * u.z - z * u.y, z * u.x - x * u.z, x * u.y - y * u.x);
//		}

		public Vec2 scale(double s) {
			return new Vec2(s * x, s * y);
		}

		public double norm() {
			return Math.sqrt(x * x + y * y);
		}

		public Vec2 rotate90() {
			return new Vec2(-y, x);
		}
		
		@Override
		public String toString() {
			return "[" + x + "," + y + "]";
		}
	}

	public static class Line {
		final Vec2 n;
		final double d;

		public Line(Vec2 n, double d) {
			super();
			this.n = n;
			this.d = d;
		}

		public Line(Vec2 u, Vec2 v) {
			super();
			var a = v.sub(u);
			this.n = a.rotate90();
			this.d = n.dot(u);

		}

		public double distance(Vec2 p) {
			return n.dot(p) - d;
		}
	}

	public static class LineSet {
		final Line[] lines;

		public LineSet(Line[] lines) {
			super();
			this.lines = lines;
		}

		public BitSet sides(Vec2 p) {
			BitSet bs = new BitSet(lines.length);
			int n = 0;
			for (Line pl : lines) {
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
			Vec2 p, q, r, s, t, u, v;

			p = randomPointOnCircle();
			q = randomPointOnCircle();
			r = randomPointOnCircle();
			s = randomPointOnCircle();
			t = randomPointOnCircle();
			u = randomPointOnCircle();
			v = randomPointOnCircle();
			
//			p = new Vec3(0.6600801845479086,0.6869711314154687,-0.30391580177567223);
//			q = new Vec3(-0.6742366761765076,0.2313361847060117,-0.7013476129168197);
//			r = new Vec3(-0.8789050674102742,-0.3717939839957966,-0.2988228839046215);
//			s = new Vec3(0.9879797851453394,0.042649965664021676,-0.14858305614378411);
//			t = new Vec3(0.8383618329421019,0.132699442805733,-0.528715703327419);
//			u = new Vec3(0.0903238706028592,-0.8855515286586693,-0.4556754201069133);


			Line p1 = new Line(p, q);
			Line p2 = new Line(p, r);
			Line p3 = new Line(p, s);
			Line p4 = new Line(p, t);
			Line p5 = new Line(p, u);
			
			Line p6 = new Line(q, r);
			Line p7 = new Line(q, s);
			Line p8 = new Line(q, t);
			Line p9 = new Line(q, u);
			
			Line p10 = new Line(r, s);
			Line p11 = new Line(r, t);
			Line p12 = new Line(r, u);
			Line p13 = new Line(s, t);
			Line p14 = new Line(s, u);
			Line p15 = new Line(t, u);
			
			Line p16 = new Line(p, v);
			Line p17 = new Line(q, v);
			Line p18 = new Line(r, v);
			Line p19 = new Line(s, v);
			Line p20 = new Line(t, v);
			Line p21 = new Line(u, v);

//			LineSet ps = new LineSet(new Line[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10});
			LineSet ps = new LineSet(new Line[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10,
					p11, p12, p13, p14, p15,
					p16, p17, p18, p19, p20, p21});
			Map<BitSet, Integer> map = new HashMap<>();

			for (int i = 0; i < 100000; i++) {
				double x = Math.random() * 2 - 1;
				double y = Math.random() * 2 - 1;
				Vec2 vv = new Vec2(x, y);
				if (vv.norm() > 1.0) {
					continue;
				}
				BitSet bs = ps.sides(vv);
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

	public static Vec2 randomPointOnCircle() {
		Vec2 p;
		double x = Math.random() * 2 - 1;
		double y = Math.random() * 2 - 1;
		Vec2 v = new Vec2(x, y);
		p = v.scale(1.0 / v.norm());
		return p;
	}
}
