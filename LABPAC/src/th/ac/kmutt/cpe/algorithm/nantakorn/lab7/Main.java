package th.ac.kmutt.cpe.algorithm.nantakorn.lab7;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {

    static class Rect {
        String id; int x, y, w, h; boolean rotated;
        Rect() {}
        Rect(String id, int w, int h) { this.id=id; this.w=w; this.h=h; }
        Rect(int w, int h) { this.w=w; this.h=h; }
        Rect(int x,int y,int w,int h,boolean rot){ this.x=x; this.y=y; this.w=w; this.h=h; this.rotated=rot; }
    }

    static class Bin {
        int W, H;
        List<Rect> used = new ArrayList<>();
        List<Rect> free = new ArrayList<>();
        boolean allowRotation;

        Bin(int W, int H, boolean allowRotation) {
            this.W=W; this.H=H; this.allowRotation=allowRotation;
            Rect whole = new Rect(); whole.x=0; whole.y=0; whole.w=W; whole.h=H;
            free.add(whole);
        }

        boolean place(Rect item) {
            BestPick pick = findBest(item);
            if (pick.node == null) return false;
            for (int i=0; i<free.size();) {
                if (splitFree(free.get(i), pick.node)) free.remove(i);
                else i++;
            }
            pruneFree();
            pick.node.id = item.id;
            used.add(pick.node);
            return true;
        }

        static class BestPick { Rect node; int areaDiff = Integer.MAX_VALUE; int sideFit = Integer.MAX_VALUE; }
        BestPick findBest(Rect item) {
            BestPick best = new BestPick();
            for (Rect fr : free) {
                if (fr.w >= item.w && fr.h >= item.h) eval(fr, item.w, item.h, false, best);
                if (allowRotation && fr.w >= item.h && fr.h >= item.w) eval(fr, item.h, item.w, true, best);
            }
            return best;
        }

        void eval(Rect fr, int w, int h, boolean rot, BestPick best) {
            int areaDiff = fr.w * fr.h - w * h;
            int sideFit  = Math.min(Math.abs(fr.w - w), Math.abs(fr.h - h));
            if (areaDiff < best.areaDiff || (areaDiff == best.areaDiff && sideFit < best.sideFit)) {
                best.areaDiff = areaDiff; best.sideFit = sideFit;
                best.node = new Rect(fr.x, fr.y, w, h, rot);
            }
        }

        boolean splitFree(Rect a, Rect b) {
            if (b.x >= a.x + a.w || b.x + b.w <= a.x || b.y >= a.y + a.h || b.y + b.h <= a.y) return false;
            if (b.x > a.x && b.x < a.x + a.w) {
                Rect n = new Rect(); n.x=a.x; n.y=a.y; n.w=b.x - a.x; n.h=a.h; free.add(n);
            }
            if (b.x + b.w < a.x + a.w) {
                Rect n = new Rect(); n.x=b.x + b.w; n.y=a.y; n.w=(a.x + a.w) - (b.x + b.w); n.h=a.h; free.add(n);
            }
            if (b.y > a.y && b.y < a.y + a.h) {
                Rect n = new Rect(); n.x=a.x; n.y=a.y; n.w=a.w; n.h=b.y - a.y; free.add(n);
            }
            if (b.y + b.h < a.y + a.h) {
                Rect n = new Rect(); n.x=a.x; n.y=b.y + b.h; n.w=a.w; n.h=(a.y + a.h) - (b.y + b.h); free.add(n);
            }
            return true;
        }

        void pruneFree() {
            for (int i=0; i<free.size(); i++) {
                Rect a = free.get(i);
                for (int j=i+1; j<free.size();) {
                    Rect b = free.get(j);
                    if (contained(a,b)) { free.remove(i); i--; break; }
                    else if (contained(b,a)) { free.remove(j); }
                    else j++;
                }
            }
        }

        static boolean contained(Rect a, Rect b) {
            return a.x>=b.x && a.y>=b.y && a.x+a.w<=b.x+b.w && a.y+a.h<=b.y+b.h;
        }
    }

    static List<List<Rect>> packAll(List<Rect> items, int binW, int binH, boolean allowRotation) {
        items.sort((a,b) -> Integer.compare(b.w*b.h, a.w*a.h));
        List<List<Rect>> binsPlaced = new ArrayList<>();
        List<Rect> remaining = new ArrayList<>(items);
        while (!remaining.isEmpty()) {
            Bin bin = new Bin(binW, binH, allowRotation);
            List<Rect> notPlaced = new ArrayList<>();
            for (Rect it : remaining) if (!bin.place(it)) notPlaced.add(it);
            binsPlaced.add(bin.used);
            remaining = notPlaced;
        }
        return binsPlaced;
    }

    static List<Rect> readCsv(Path p) throws IOException {
        List<String> lines = Files.readAllLines(p);
        List<Rect> items = new ArrayList<>();
        for (String line : lines) {
            String s = line.trim();
            if (s.isEmpty() || s.startsWith("#")) continue;
            String[] a = s.split(",");
            try {
                if (a.length >= 2) {
                    double wd = Double.parseDouble(a[0].trim());
                    double hd = Double.parseDouble(a[1].trim());
                    int w = (int)Math.round(wd);
                    int h = (int)Math.round(hd);
                    items.add(new Rect(w, h));
                }
            } catch (NumberFormatException ignored) {}
        }
        return items;
    }

    public static void main(String[] args) {
        if (args.length < 4) {
            System.err.println("null");
            System.exit(1);
        }
        try {
            Path in = Paths.get(args[0]);
            int binW = Integer.parseInt(args[1]);
            int binH = Integer.parseInt(args[2]);
            boolean allowRotation = Boolean.parseBoolean(args[3]);

            List<Rect> items = readCsv(in);
            List<List<Rect>> bins = packAll(items, binW, binH, allowRotation);

            System.out.println("Total items = " + items.size());
            System.out.println("Total bins = " + bins.size());

            for (int i=0; i<bins.size(); i++) {
                System.out.println("\nBin " + (i+1));
                for (Rect r : bins.get(i)) {
                    System.out.printf("  (%d,%d) %dx%d rot=%s%n", r.x, r.y, r.w, r.h, r.rotated);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
