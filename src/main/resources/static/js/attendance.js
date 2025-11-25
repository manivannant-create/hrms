document.addEventListener('DOMContentLoaded', function() {
    var calendarEl = document.getElementById('calendar');
    var calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: 'dayGridMonth',
        events: function(fetchInfo, successCallback, failureCallback) {
            $.ajax({
                type: 'GET',
                url: '/api/attendance/my?month=' + (fetchInfo.start.getMonth() + 1),
                headers: { 'Authorization': 'Bearer ' + localStorage.getItem('jwt') },
                success: function(response) {
                    var events = response.map(function(attendance) {
                        var color;
                        switch (attendance.type) {
                            case 'Present':
                                color = 'green';
                                break;
                            case 'Leave':
                                color = 'red';
                                break;
                            case 'WFH':
                                color = 'blue';
                                break;
                            case 'Holiday':
                                color = 'yellow';
                                break;
                        }
                        return {
                            title: attendance.type,
                            start: attendance.date,
                            backgroundColor: color,
                            borderColor: color
                        };
                    });
                    successCallback(events);
                },
                error: function(xhr, status, error) {
                    failureCallback(error);
                }
            });
        }
    });
    calendar.render();
});
