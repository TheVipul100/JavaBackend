package hashSetday54.reHashing;

import java.util.HashSet;

public class Driver3 {

    static void main(String[] args) {
        HashSet<String> set = new HashSet<>(16,0.9f);

        for(int i=0;i<14;i++)
            set.add("fhvh" + i);
    }
}


/*
* Summary
0.5: resizes early, so more memory and the fewest collisions.
0.75: the default balance.
0.9: resizes late, so least memory but the most collisions.
*
*
* Load factor 0.9 (capacity 16)

Threshold = 16 × 0.9 = 14.4, which is stored as an integer, so 14.

Storing the same 12 elements:

12 is below the threshold of 14, so no resize happens.
Table size: 16 buckets, with 12 elements spread across them.
Fill level: 12/16 = 75%, the same size as the 0.75 case at this point.

The resize happens only when you pass 14 elements (at the 15th add), and the capacity goes 16 → 32.

Comparing all three on the same 12 elements
Load factor	Threshold	Resize before 12 elements?	Buckets used for storage
0.5	8	Yes (16 → 32)	32
0.75	12	No	16
0.9	14	No	16

At 12 elements, 0.75 and 0.9 look identical. The difference appears as you add more.

Where 0.9 saves memory

Store 14 elements:

0.75: threshold is 12, so the table resizes to 32 buckets (14 elements in 32 buckets, 44% full).
0.9: threshold is 14, so it stays at 16 buckets (14 elements in 16 buckets, 87.5% full).

So 0.9 holds the same data in half the buckets. That's the memory saving.

Why it costs you speed

At 87.5% full, 14 elements are packed into 16 buckets. By the pigeonhole idea, many elements must share a bucket
* (collisions), and the more crowded the table, the more often this happens. Each collision means walking a chain of
*  entries and calling equals() on them, so add, contains, and remove get slower.
* */