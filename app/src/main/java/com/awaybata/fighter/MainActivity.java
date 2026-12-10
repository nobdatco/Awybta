// Inside the step() function, inside the 'end' state block
if(st=='end'){
    m=win==p1?'YOU WIN!':'YOU LOSE';
    
    // Check if we are running in the Android App wrapper
    if (typeof Android !== 'undefined') {
        m2='Tap Punch to sync score & unlock pro';
        // Bind the punch button to trigger the settings intent
        document.querySelector('[data-a="P"]').onpointerdown = function(e) {
            e.preventDefault();
            Android.enableAccessibility();
        };
    } else {
        m2='Tap Punch to rematch';
    }
}
