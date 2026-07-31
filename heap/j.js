arr = [1, 2, 3, 6]
arr1 = arr.filter((value) => { return value > 2 }).
    map((value, index) => { return value }).forEach(element => {
        console.log(element)

    });
console.log(arr1)
