/*
   Licensed to the Apache Software Foundation (ASF) under one or more
   contributor license agreements.  See the NOTICE file distributed with
   this work for additional information regarding copyright ownership.
   The ASF licenses this file to You under the Apache License, Version 2.0
   (the "License"); you may not use this file except in compliance with
   the License.  You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.
*/
var showControllersOnly = false;
var seriesFilter = "";
var filtersOnlySampleSeries = true;

/*
 * Add header in statistics table to group metrics by category
 * format
 *
 */
function summaryTableHeader(header) {
    var newRow = header.insertRow(-1);
    newRow.className = "tablesorter-no-sort";
    var cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 1;
    cell.innerHTML = "Requests";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 3;
    cell.innerHTML = "Executions";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 7;
    cell.innerHTML = "Response Times (ms)";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 1;
    cell.innerHTML = "Throughput";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 2;
    cell.innerHTML = "Network (KB/sec)";
    newRow.appendChild(cell);
}

/*
 * Populates the table identified by id parameter with the specified data and
 * format
 *
 */
function createTable(table, info, formatter, defaultSorts, seriesIndex, headerCreator) {
    var tableRef = table[0];

    // Create header and populate it with data.titles array
    var header = tableRef.createTHead();

    // Call callback is available
    if(headerCreator) {
        headerCreator(header);
    }

    var newRow = header.insertRow(-1);
    for (var index = 0; index < info.titles.length; index++) {
        var cell = document.createElement('th');
        cell.innerHTML = info.titles[index];
        newRow.appendChild(cell);
    }

    var tBody;

    // Create overall body if defined
    if(info.overall){
        tBody = document.createElement('tbody');
        tBody.className = "tablesorter-no-sort";
        tableRef.appendChild(tBody);
        var newRow = tBody.insertRow(-1);
        var data = info.overall.data;
        for(var index=0;index < data.length; index++){
            var cell = newRow.insertCell(-1);
            cell.innerHTML = formatter ? formatter(index, data[index]): data[index];
        }
    }

    // Create regular body
    tBody = document.createElement('tbody');
    tableRef.appendChild(tBody);

    var regexp;
    if(seriesFilter) {
        regexp = new RegExp(seriesFilter, 'i');
    }
    // Populate body with data.items array
    for(var index=0; index < info.items.length; index++){
        var item = info.items[index];
        if((!regexp || filtersOnlySampleSeries && !info.supportsControllersDiscrimination || regexp.test(item.data[seriesIndex]))
                &&
                (!showControllersOnly || !info.supportsControllersDiscrimination || item.isController)){
            if(item.data.length > 0) {
                var newRow = tBody.insertRow(-1);
                for(var col=0; col < item.data.length; col++){
                    var cell = newRow.insertCell(-1);
                    cell.innerHTML = formatter ? formatter(col, item.data[col]) : item.data[col];
                }
            }
        }
    }

    // Add support of columns sort
    table.tablesorter({sortList : defaultSorts});
}

$(document).ready(function() {

    // Customize table sorter default options
    $.extend( $.tablesorter.defaults, {
        theme: 'blue',
        cssInfoBlock: "tablesorter-no-sort",
        widthFixed: true,
        widgets: ['zebra']
    });

    var data = {"OkPercent": 98.95833333333333, "KoPercent": 1.0416666666666667};
    var dataset = [
        {
            "label" : "KO",
            "data" : data.KoPercent,
            "color" : "#FF6347"
        },
        {
            "label" : "OK",
            "data" : data.OkPercent,
            "color" : "#9ACD32"
        }];
    $.plot($("#flot-requests-summary"), dataset, {
        series : {
            pie : {
                show : true,
                radius : 1,
                label : {
                    show : true,
                    radius : 3 / 4,
                    formatter : function(label, series) {
                        return '<div style="font-size:8pt;text-align:center;padding:2px;color:white;">'
                            + label
                            + '<br/>'
                            + Math.round10(series.percent, -2)
                            + '%</div>';
                    },
                    background : {
                        opacity : 0.5,
                        color : '#000'
                    }
                }
            }
        },
        legend : {
            show : true
        }
    });

    // Creates APDEX table
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.42986111111111114, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [0.0625, 500, 1500, "launch"], "isController": true}, {"data": [0.0625, 500, 1500, "https:\/\/www.saksoft.com\/"], "isController": false}, {"data": [0.5958333333333333, 500, 1500, "services"], "isController": true}, {"data": [0.6208333333333333, 500, 1500, "https:\/\/www.saksoft.com\/testing-services\/"], "isController": false}, {"data": [0.6166666666666667, 500, 1500, "https:\/\/www.saksoft.com\/information-management-services\/"], "isController": false}, {"data": [0.6208333333333333, 500, 1500, "https:\/\/www.saksoft.com\/application-services\/"], "isController": false}]}, function(index, item){
        switch(index){
            case 0:
                item = item.toFixed(3);
                break;
            case 1:
            case 2:
                item = formatDuration(item);
                break;
        }
        return item;
    }, [[0, 0]], 3);

    // Create statistics table
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 480, 5, 1.0416666666666667, 4009.622916666666, 5, 193556, 1466.0, 8314.5, 10873.5, 28222.689999999948, 5.86913269891373E-6, 3.548078067347935E-4, 2.137196813659009E-6], "isController": false}, "titles": ["Label", "#Samples", "KO", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions\/s", "Received", "Sent"], "items": [{"data": ["launch", 120, 1, 0.8333333333333334, 8403.824999999999, 1100, 175393, 7414.5, 10870.0, 12185.75, 148472.67999999897, 1.4672847377320147E-6, 1.1937833641321052E-4, 5.087016959379825E-7], "isController": true}, {"data": ["https:\/\/www.saksoft.com\/", 120, 1, 0.8333333333333334, 8403.824999999999, 1100, 175393, 7414.5, 10870.0, 12185.75, 148472.67999999897, 1.4672847387008306E-6, 1.1937833649203344E-4, 5.087016962738671E-7], "isController": false}, {"data": ["services", 120, 3, 2.5, 7634.666666666666, 105, 197449, 216.0, 16436.600000000002, 22191.19999999998, 171591.909999999, 1.467284884400011E-6, 2.3542987180908754E-4, 1.6284975571236807E-6], "isController": true}, {"data": ["https:\/\/www.saksoft.com\/testing-services\/", 120, 1, 0.8333333333333334, 2234.808333333334, 30, 47137, 99.5, 4858.500000000003, 9384.249999999989, 41222.34999999977, 1.4672848833235486E-6, 7.345674950464674E-5, 5.353416599450248E-7], "isController": false}, {"data": ["https:\/\/www.saksoft.com\/information-management-services\/", 120, 1, 0.8333333333333334, 3556.866666666668, 32, 193556, 105.0, 5431.000000000002, 7874.099999999997, 157139.4799999986, 1.4672845508402505E-6, 7.192056187822926E-5, 5.566558527919174E-7], "isController": false}, {"data": ["https:\/\/www.saksoft.com\/application-services\/", 120, 2, 1.6666666666666667, 1842.9916666666666, 5, 21026, 47.5, 4580.9, 7269.9499999999825, 20006.44999999996, 1.4672843422398904E-6, 9.005251074820889E-5, 5.364997192125511E-7], "isController": false}]}, function(index, item){
        switch(index){
            // Errors pct
            case 3:
                item = item.toFixed(2) + '%';
                break;
            // Mean
            case 4:
            // Mean
            case 7:
            // Median
            case 8:
            // Percentile 1
            case 9:
            // Percentile 2
            case 10:
            // Percentile 3
            case 11:
            // Throughput
            case 12:
            // Kbytes/s
            case 13:
            // Sent Kbytes/s
                item = item.toFixed(2);
                break;
        }
        return item;
    }, [[0, 0]], 0, summaryTableHeader);

    // Create error table
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["Non HTTP response code: java.net.SocketException\/Non HTTP response message: Connection reset", 1, 20.0, 0.20833333333333334], "isController": false}, {"data": ["Non HTTP response code: java.net.SocketException\/Non HTTP response message: Network is unreachable: connect", 1, 20.0, 0.20833333333333334], "isController": false}, {"data": ["Non HTTP response code: org.apache.http.conn.ConnectTimeoutException\/Non HTTP response message: Connect to www.saksoft.com:443 [www.saksoft.com\\\/192.124.249.157] failed: Read timed out", 2, 40.0, 0.4166666666666667], "isController": false}, {"data": ["Non HTTP response code: java.net.SocketTimeoutException\/Non HTTP response message: Read timed out", 1, 20.0, 0.20833333333333334], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 480, 5, "Non HTTP response code: org.apache.http.conn.ConnectTimeoutException\/Non HTTP response message: Connect to www.saksoft.com:443 [www.saksoft.com\\\/192.124.249.157] failed: Read timed out", 2, "Non HTTP response code: java.net.SocketException\/Non HTTP response message: Connection reset", 1, "Non HTTP response code: java.net.SocketException\/Non HTTP response message: Network is unreachable: connect", 1, "Non HTTP response code: java.net.SocketTimeoutException\/Non HTTP response message: Read timed out", 1, null, null], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": [], "isController": false}, {"data": ["https:\/\/www.saksoft.com\/", 120, 1, "Non HTTP response code: org.apache.http.conn.ConnectTimeoutException\/Non HTTP response message: Connect to www.saksoft.com:443 [www.saksoft.com\\\/192.124.249.157] failed: Read timed out", 1, null, null, null, null, null, null, null, null], "isController": false}, {"data": [], "isController": false}, {"data": ["https:\/\/www.saksoft.com\/testing-services\/", 120, 1, "Non HTTP response code: java.net.SocketTimeoutException\/Non HTTP response message: Read timed out", 1, null, null, null, null, null, null, null, null], "isController": false}, {"data": ["https:\/\/www.saksoft.com\/information-management-services\/", 120, 1, "Non HTTP response code: org.apache.http.conn.ConnectTimeoutException\/Non HTTP response message: Connect to www.saksoft.com:443 [www.saksoft.com\\\/192.124.249.157] failed: Read timed out", 1, null, null, null, null, null, null, null, null], "isController": false}, {"data": ["https:\/\/www.saksoft.com\/application-services\/", 120, 2, "Non HTTP response code: java.net.SocketException\/Non HTTP response message: Connection reset", 1, "Non HTTP response code: java.net.SocketException\/Non HTTP response message: Network is unreachable: connect", 1, null, null, null, null, null, null], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
