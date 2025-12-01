/**
 * Author: ben
 * Version: 0.1
 * Date: 2015.8.31
 */
var count = 0;

(function($) {

	$.fn.signpad = function(options) {

//		showLoading();

		var defaults = {
			count:0,
			signpadObj:null,
			signcontainer:$('#signature_container'),
			signpadCanvasContainer: $('#signature_pad'),
			signpadCanvas: $('#signature_canvas'),
			signpadImageContainer: $('#signature_container'),
			signpadImage: $('#signature_image')

		};
		options = $.extend(defaults, options);


		options.count = 0;

		  // Bind an event handler to window throttledresize event that, when triggered,
		  // passes a reference of itself that is accessible by the callback function.
		  $( window ).on( "throttledresize", throttledresizeHandler );

		  function throttledresizeHandler( event ) {
			  options.count++;
			  console.log(count+"> signpad width is "+$(window).width());
			  console.log(count+"> signpad height is "+$(window).height());
			  /*
			  if(options.signpadObj){
				  options.signpadObj.updateOptions({
					validateFields : false,
					penWidth: 5,
					penCap:"round",
					drawOnly: true
				 });
			  }*/
			  if(options.signpadCanvas!=null){
				  if(options.count==1){
					  //$('.clearButton').trigger("click");
					  //options.signpadCanvasContainer.enhanceWithin();
				  }

				  var pad_width=$(window).width()-50;
				  var pad_height=$(window).height()-150;
				  //options.signpadCanvas.attr('width',new_width);
				  //options.signpadCanvas.canvas.height=new_height;
				  options.signpadCanvas.prop('width',pad_width);
				  options.signpadCanvas.prop('height',pad_height);
				  options.signpadCanvasContainer.width(pad_width+5);
				  options.signpadCanvasContainer.height(pad_height+5);
				  var context=options.signpadCanvas[0].getContext("2d");
				  //context.imageSmoothingEnabled=false;
				  context.lineWidth=5;
				  context.lineCap="round";
				  context.strokeStyle="#145394";


				  /*
				  if(options.signpadObj){
					  options.signpadObj.updateOptions({
						validateFields : false,
						penWidth: 5,
						penCap:"round",
						drawOnly: true
					 });
				  }*/


				  options.signpadCanvasContainer.enhanceWithin();
				  if(options.count==1){
					  options.signpadImage.prop('width',pad_width);
					  options.signpadImage.prop('height',pad_height);
					  options.signpadImageContainer.height(pad_height+5);
					  options.signpadImageContainer.height(pad_height+5);
					  options.signpadImageContainer.enhanceWithin();
				  }

			  }

		  }

		  // You can also manually force this event to fire.
//		  $( window ).trigger( "throttledresize" );
//		  hideLoading();


	};


}(jQuery));

function loadBase64Image(containerId, canvasId, imageData) {
	if (imageData) {
    var canvas = document.getElementById(canvasId);
    var context2d = canvas.getContext('2d');
    var image = new Image();
    if (containerId) $('#' + containerId).show();
    image.src = imageData;
    image.onload = function () {
      context2d.drawImage(image, 0, 0);
    };
    //context2d.drawImage(image, 0, 0);
  }
  // else {
  // 	if (containerId) $('#' + containerId).hide();
  // }
}
