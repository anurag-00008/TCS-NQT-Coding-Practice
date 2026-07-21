#include <bits/stdc++.h>
using namespace std;

int countPairs(vector<int> &arr, int T) {
    unordered_map<int, int> freq;
    int count = 0;

    for (int x : arr) {
        int rem = ((x % T) + T) % T;
        int need = (T - rem) % T;

        if (freq[need] > 0) {
            count++;
            freq[need]--;
        } else {
            freq[rem]++;
        }
    }

    return count;
}

int main() {
    int n, T;

    cout << "Enter number of elements: ";
    cin >> n;

    vector<int> arr(n);

    cout << "Enter the elements: ";
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    cout << "Enter T: ";
    cin >> T;

    int ans = countPairs(arr, T);

    cout << "Number of disjoint pairs = " << ans << endl;

    return 0;
}