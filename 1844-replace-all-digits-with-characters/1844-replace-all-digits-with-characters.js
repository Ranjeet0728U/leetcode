var replaceDigits = function(s) {
    const n = s.length;
    let result = s.split('')

    for(let i = 1; i < n; i++){
        if(s[i] >= '0' && s[i] <= '9'){
            const prev = s.charCodeAt(i -1) + Number(s[i])
            result[i] = String.fromCharCode(prev)
        }
    }
    return result.join('');
};