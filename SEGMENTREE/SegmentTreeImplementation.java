import java.util.*;

class SegmentTreeImplementation {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter array elements");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int tree[] = new int[2 * n];
        build(tree, a, n);

        System.out.println("Enter no of queries");
        int m = sc.nextInt();
        while (m-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            int ans = query(tree, n, l, r);
            System.out.println(ans);
        }

        // Update
        System.out.println("Enter position and value to update");
        int pos = sc.nextInt();
        int val = sc.nextInt();
        update(tree, a, n, pos, val);

        // New query after update
        System.out.println("Enter new range to query after update");
        int l = sc.nextInt();
        int r = sc.nextInt();
        System.out.println(query(tree, n, l, r));
    }

    public static void build(int tree[], int a[], int n) {
        for (int i = 0; i < n; i++) {
            tree[n + i] = a[i];
        }
        for (int i = n - 1; i > 0; i--) {
            tree[i] = Math.min(tree[2 * i], tree[2 * i + 1]);
        }
    }

    public static int query(int tree[], int n, int l, int r) {
        int res = Integer.MAX_VALUE;
        l = l + n;
        r = r + n + 1;
        while (l < r) {
            if ((l & 1) == 1) {
                res = Math.min(res, tree[l]);
                l++;
            }
            if ((r & 1) == 1) {
                r--;
                res = Math.min(res, tree[r]);
            }
            l = l / 2;
            r = r / 2;
        }
        return res;
    }

    public static void update(int tree[], int a[], int n, int pos, int val) {
        a[pos] = val;
        pos = pos + n;
        tree[pos] = val;
        while (pos > 1) {
            pos = pos >> 1;
            tree[pos] = Math.min(tree[2 * pos], tree[2 * pos + 1]);
        }
    }
}
