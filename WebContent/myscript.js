var app = angular.module('myApp', []);
app.controller('myCtrl', function($scope) {
	
	$scope.uppertable=true;
	$scope.lowertable=true;
	$scope.totspnt=true;
	$scope.mnthspnt=true;

	
	
	$scope.showall=function(){
		$scope.uppertable=true;
	
	}
	$scope.showallexp=function(){
		$scope.totspnt=true;
	
	}
	$scope.showmonthexp=function(){
		$scope.mnthspnt=true;
	
	}
	$scope.showmonth=function(){
		$scope.lowertable=true;
	
	}
});