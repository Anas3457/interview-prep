## My Problem-Solving Process

1. **Understand the problem** - Restate it in my own words and check constraints/edge cases out loud (empty input, single element, duplicates, negative numbers, etc.).

2. **Write the brute force solution** - Get something correct on the board first, even if I can see a better approach already.

3. **State time and space complexity out loud** - Look at loops to gauge time (one loop = O(n), nested = O(n²)) and extra variables/structures to gauge space.

4. **Name the bottleneck** - Ask what specific repeated work is making the brute force slow (usually re-scanning data already seen, or redoing a computation).

5. **Match the bottleneck to a tool**:
   - Fast "have I seen this?" lookups → HashSet
   - Need a value/count tied to a key → HashMap
   - Sorted-order tricks → sort or two pointers
   - Window of elements → sliding window
   - Smallest/largest so far → heap
   - Repeated subproblems → memoization/DP

6. **Rewrite the optimized solution** - Implement it with the chosen tool, keeping the code clean rather than leaving in leftovers from the brute-force draft.

7. **Re-state the new complexity and the trade-off** - Confirm the new time/space complexity and explicitly name what was traded (e.g., "went from O(1) space to O(n) space to bring time down from O(n²) to O(n)").

8. **Sanity-check with edge cases** - Trace through an empty array, a single-element array, and an all-duplicates case before calling it done.